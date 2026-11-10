package org.firstinspires.ftc.teamcode.OpModes.TeleOp.TestingTeleops.OuttakeTets;

import com.bylazar.ftcontrol.panels.Panels;
import com.bylazar.ftcontrol.panels.configurables.annotations.Configurable;
import com.bylazar.ftcontrol.panels.integration.TelemetryManager;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.Range;

@Configurable
@TeleOp(name = "ShooterTuning", group = "Testing")
public class MotorPosTest extends LinearOpMode {

    public static double targetDeg = 0;
    public static double power = 0.15;

    private DcMotor motor;
    private double ticksPerRev;

    @Override
    public void runOpMode() throws InterruptedException {
        TelemetryManager panels = Panels.getTelemetry();

        motor = hardwareMap.get(DcMotor.class, "m");
        ticksPerRev = motor.getMotorType().getTicksPerRev();

        targetDeg = 0;
        motor.setPower(0);
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        motor.setTargetPosition(0);
        motor.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        waitForStart();

        while (opModeIsActive()) {
            setTargetDeg(targetDeg);

            panels.debug("Target deg: " + getTargetDeg());
            panels.debug("Current deg: " + getCurrentDeg());
            panels.update(telemetry);

            sleep(20);
        }

        motor.setPower(0);
    }

    public void setTargetDeg(double degrees) {
        double target = Range.clip(degrees, 0, 360);
        motor.setTargetPosition(
                (int) Math.round(target / 360.0 * ticksPerRev)
        );
        motor.setPower(Range.clip(power, 0, 1));
    }

    public double getTargetDeg() {
        return motor.getTargetPosition() * 360.0 / ticksPerRev;
    }

    public double getCurrentDeg() {
        return motor.getCurrentPosition() * 360.0 / ticksPerRev;
    }
}