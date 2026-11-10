//package org.firstinspires.ftc.teamcode.Subsystems.Drive;
//
//
//import static org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit.INCH;
//
//import com.pedropathing.geometry.Pose;
//import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
//
//import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
//import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
//import org.firstinspires.ftc.robotcore.external.navigation.UnnormalizedAngleUnit;
//import org.firstinspires.ftc.teamcode.Utils.HardwareRobot;
//
//public class OdomSubsystem {
//
//    private GoBildaPinpointDriver pinpoint;
//
//    // robot pose values (in inches / radians)
//    private double ROx1;            // Robot X
//    private double ROy1;            // Robot Y
//    private double ROh;             // Robot heading
//    private double Vx, Vy, omega;   // Robot Velocity
//    private double distFromOrigin;  //self explanitory
//
//
//
//    /**
//     * Constructor
//     * @param x1,y1,h initial position
//     */
//
//    public OdomSubsystem(GoBildaPinpointDriver pinpoint, double x1, double y1, double h) {
//        this.pinpoint = pinpoint;
//        pinpoint.setOffsets(-24.64271, -95.64271, INCH); //TODO: Tune
//        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD); //TODO: Match pods
//        pinpoint.setEncoderDirections(
//                GoBildaPinpointDriver.EncoderDirection.FORWARD, //TODO: Tune
//                GoBildaPinpointDriver.EncoderDirection.FORWARD  //TODO: Tune
//        );
//        setPinpoint(x1, y1, h);
//    }
//    public void updateOdom() {
//        if (pinpoint == null) return;
//        pinpoint.update();
//        ROx1 = pinpoint.getPosition().getX(INCH);
//        ROy1 = pinpoint.getPosition().getY(INCH);
//        ROh = pinpoint.getPosition().getHeading(AngleUnit.RADIANS);
//        ///Note if the below doesnt work use 5 point
//        Vx = pinpoint.getVelX(INCH);
//        Vy = pinpoint.getVelY(INCH);
//        omega = pinpoint.getHeadingVelocity(UnnormalizedAngleUnit.RADIANS);
//        ///Might need acceleraation for SOTM
//        distFromOrigin = Math.hypot(ROx1, ROy1);
//
//    }
//
//    public void setPinpoint(double x1, double y1, double h) {
//        if (pinpoint == null) return;
//        pinpoint.setPosition(new Pose2D(INCH, x1, y1, AngleUnit.RADIANS, h));
//        ROx1 = x1;
//        ROy1 = y1;
//        ROh = h;
//        distFromOrigin = Math.hypot(ROx1, ROy1);
//    }
//
//    public void resetPinpoint() {
//        if (pinpoint == null) return;
//        pinpoint.resetPosAndIMU();
//        try {
//            Thread.sleep(300);
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//            throw new RuntimeException(e);
//        }
//        updateOdom();
//    }
//
//
//    /**
//     * @param values contains 5 values. first value is values[0]
//     * @param dtSeconds spacing between values
//     */
//    public static double fivePoint(double[] values, double dtSeconds) {
//        if (!Double.isFinite(dtSeconds) || dtSeconds <= 0) {
//            return -1;
//        }
//        if (values == null || values.length != 5) {
//            return -1;
//        }
//        return (values[0] - 8 * values[1] + 8 * values[3] - values[4])
//                / (12 * dtSeconds);
//    }
//
//
//    // Getters
//    public double getEncoderX() { return pinpoint.getEncoderX(); }
//    public double getEncoderY() { return pinpoint.getEncoderY(); }
//    public double getYawScalar() { return pinpoint.getYawScalar(); }
//    public double getROh() { return ROh; }
//    public double getROx1() { return ROx1; }
//    public double getROy1() { return ROy1; }
//
//    public double getVx() {
//        return Vx;
//    }
//
//    public double getVy() {
//        return Vy;
//    }
//
//    public double getOmega() {
//        return omega;
//    }
//
//    public double getDistFromOrigin() { return distFromOrigin; }
//
//
//    public Pose getOdomPose(){
//        return new Pose(ROx1, ROy1, ROh);
//    }
//}
