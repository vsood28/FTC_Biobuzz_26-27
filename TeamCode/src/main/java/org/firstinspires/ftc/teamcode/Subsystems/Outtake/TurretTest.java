package org.firstinspires.ftc.teamcode.Subsystems.Outtake;

import com.arcrobotics.ftclib.controller.PDController;
import com.arcrobotics.ftclib.controller.PIDController;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.bylazar.ftcontrol.panels.configurables.annotations.Configurable;
import com.bylazar.ftcontrol.panels.plugins.html.primitives.P;
import com.bylazar.telemetry.PanelsTelemetry;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.Timer;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.OpModes.Auto.Positions;
import org.firstinspires.ftc.teamcode.Utils.pedroPathing.Constants;

import java.util.List;
@Configurable
@TeleOp(name = "Turret (Test) Viir")
public class TurretTest extends LinearOpMode {
    public Motor turret;
    public PIDController pd;
    public static double p = 0.0025;
    public static double i = 0.00;
    public static double d = 0.00005;
    public static double position = 0;
    //public PanelsTelemetry pt = new PanelsTelemetry.INSTANCE()
    @Override
    public void runOpMode() throws InterruptedException {
        pd = new PIDController(p, i, d);
        turret = new Motor(hardwareMap, "turret", Motor.GoBILDA.RPM_1150);
        turret.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turret.motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        turret.setRunMode(Motor.RunMode.RawPower);
        turret.setInverted(true);
        turret.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        turret.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        waitForStart();
        while (opModeIsActive()) {
            pd.setP(p);
            pd.setD(d);
            pd.setI(i);
            double power = pd.calculate(turret.getCurrentPosition(), position);
            power = Math.max(-1, Math.min(power, 1));
            //turret.set(power);
            telemetry.addData("Turret pos", turret.getCurrentPosition());
            telemetry.update();
        }
    }
}
