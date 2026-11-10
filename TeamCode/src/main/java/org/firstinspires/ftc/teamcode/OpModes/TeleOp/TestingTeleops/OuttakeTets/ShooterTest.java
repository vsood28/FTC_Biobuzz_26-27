package org.firstinspires.ftc.teamcode.OpModes.TeleOp.TestingTeleops.OuttakeTets;

import com.arcrobotics.ftclib.controller.PDController;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.bylazar.ftcontrol.panels.Panels;
import com.bylazar.ftcontrol.panels.configurables.annotations.Configurable;
import com.bylazar.ftcontrol.panels.integration.TelemetryManager;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

//USE THESE AS CONSTANTS
@TeleOp(name = "PD Tuning Shooter + SERVO")
@Configurable
public class ShooterTest extends LinearOpMode {
    //TESTING RESULTS: SET SERVO POSITION TO 0.9 AND PUT ALL THE WAY DOWN
    //P = 0.005
    //D = 0.0004
    //OPTIMAL VELO RANGE: 700-1000
    public static double p = 0.01;
    public static double d = 0.0004;
    public static double velo = 0;
    public static double ha = 0.0;
    public PDController pd;
    public Motor shooter1;
    //0-0.9
    //hoodangle starts and 1 and moves to 0 to go higher, ie 1 = smallest angle 0 = largest angle with horizontal


    @Override
    public void runOpMode() throws InterruptedException {
        TelemetryManager panels = Panels.getTelemetry();
        pd = new PDController(p, d);
        shooter1 = new Motor(hardwareMap, "s1", Motor.GoBILDA.BARE);
        shooter1.set(0);
        shooter1.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shooter1.setRunMode(Motor.RunMode.RawPower);
        shooter1.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooter1.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        panels.update(telemetry);
        waitForStart();

        while (opModeIsActive()) {
            pd.setP(p);
            pd.setD(d);

            double target = velo;
            double current = shooter1.getCorrectedVelocity();
            double error = target - current;
            double power = Math.max(-1,Math.min(pd.calculate(current, target), 1));
            double servoPosition = Range.clip(ha, 0, 1);

            shooter1.set(power);
//            angle.setPosition(servoPosition);

            panels.update(telemetry);
            sleep(20);//get rid of idk it a saftey thing
        }
    }
}
