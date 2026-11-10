public class DerivativeCheck {
    public static double fivePoint(double[] samples, double dtSeconds) {
        requirePositiveFinite(dtSeconds, "dtSeconds");
        if (samples == null || samples.length != 5) {
            throw new IllegalArgumentException("Exactly five samples are required");
        }
        for (double sample : samples) {
            if (!Double.isFinite(sample)) {
                throw new IllegalArgumentException("Samples must be finite");
            }
        }
        return (samples[0] - 8 * samples[1] + 8 * samples[3] - samples[4])
                / (12 * dtSeconds);
    }

    /**
     * Sign-based sliding-mode observer (reference PDF, slides 12-14).
     * Call once per new sample with elapsed seconds and persistent state.
     * Ls corrects the estimated signal; Lv corrects its derivative. Both need tuning
     * for the signal's units/noise. This is the sign variant, not the clipped variant.
     * First call seeds the signal from the measurement and returns zero.
     * Use separate states for every axis AND every differentiation stage.
     * For angles, pass an unwrapped heading. Reset state after pose resets.
     */
    public static double smo(double measurement, double dtSeconds,
                             SmoState state, double ls, double lv) {
        requirePositiveFinite(dtSeconds, "dtSeconds");
        requirePositiveFinite(ls, "ls");
        requirePositiveFinite(lv, "lv");
        java.util.Objects.requireNonNull(state, "state");
        if (!Double.isFinite(measurement)) {
            throw new IllegalArgumentException("Measurement must be finite");
        }
        if (!state.initialized) {
            state.estimate = measurement;
            state.derivative = 0;
            state.initialized = true;
            return 0;
        }
        state.estimate += state.derivative * dtSeconds;
        double correction = Math.signum(measurement - state.estimate);
        state.estimate += ls * correction * dtSeconds;
        state.derivative += lv * correction * dtSeconds;
        return state.derivative;
    }

    /** Persistent state for ONE signal, e.g. x position or x velocity. */
    public static final class SmoState {
        private boolean initialized;
        private double estimate;
        private double derivative;

        public void reset() {
            initialized = false;
            estimate = 0;
            derivative = 0;
        }
    }

    private static void requirePositiveFinite(double value, String name) {
        if (!Double.isFinite(value) || value <= 0) {
            throw new IllegalArgumentException(name + " must be finite and positive");
        }
    }


static void near(double got, double want) {
 if (Math.abs(got-want)>1e-8) throw new AssertionError(got+" != "+want);
}
public static void main(String[] args) {
 double dt=0.02;
 for(int degree=0; degree<=4; degree++) {
  double[] samples=new double[5];
  for(int i=0;i<5;i++) samples[i]=Math.pow(1+i*dt,degree);
  near(fivePoint(samples,dt),degree==0?0:degree*Math.pow(1+2*dt,degree-1));
 }
 near(fivePoint(new double[]{0,2,4,6,8},0.5),4);
 SmoState pos=new SmoState(), vel=new SmoState();
 near(smo(10,0.1,pos,4,125),0);
 near(smo(11,0.1,pos,4,125),12.5);
 near(smo(11,0.1,pos,4,125),0);
 near(smo(3,0.1,vel,4,125),0);
 near(smo(3,0.1,vel,4,125),0);
 pos.reset(); near(smo(50,0.1,pos,4,125),0);
 int rejected=0;
 try { fivePoint(new double[4],1); } catch(IllegalArgumentException e) { rejected++; }
 try { fivePoint(new double[5],0); } catch(IllegalArgumentException e) { rejected++; }
 try { smo(Double.NaN,1,pos,4,125); } catch(IllegalArgumentException e) { rejected++; }
 try { smo(1,1,pos,-4,125); } catch(IllegalArgumentException e) { rejected++; }
 if(rejected!=4) throw new AssertionError("validation");
 System.out.println("PASS: polynomial derivatives, velocity input, SMO updates, independent state, reset, invalid inputs");
}
}
