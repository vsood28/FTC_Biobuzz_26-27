package org.firstinspires.ftc.teamcode.OpModes.TeleOp.TestingTeleops.OuttakeTets;

import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.bylazar.ftcontrol.panels.plugins.html.primitives.P;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.OpModes.TeleOp.TestingTeleops.Good.FMotorTest;
import org.firstinspires.ftc.teamcode.Subsystems.Outtake.Turret;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.bylazar.ftcontrol.panels.configurables.annotations.Configurable;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.Subsystems.Drive.DriveSubsystem;
import org.firstinspires.ftc.teamcode.Utils.pedroPathing.Constants;

//2
@Configurable
@TeleOp(name = "SwitchBackTest12" + "")
public class SwitchBackTest extends LinearOpMode {

    public Motor turr;
    public Turret sub;
    public static Pose sp = new Pose(24, 24, Math.toRadians(90)); //robot starts at 90 turret at 0
    public static double x = 60;
    public static double y = 60;
    public  Pose RedGoalClose = new Pose(x,y);
    public Motor leftFront;
    public Motor rightFront;
    public Motor leftBack;
    public Motor rightBack;

    public DriveSubsystem drive;
    public Follower follower;

    public double angle;


    @Override
    public void runOpMode() throws InterruptedException {
        leftFront = new Motor(hardwareMap, "lfw", Motor.GoBILDA.RPM_435);
        rightFront = new Motor(hardwareMap, "rfw", Motor.GoBILDA.RPM_435);
        leftBack = new Motor(hardwareMap, "lbw", Motor.GoBILDA.RPM_435);
        rightBack = new Motor(hardwareMap, "rbw", Motor.GoBILDA.RPM_435);

        for (Motor motor : new Motor[]{leftFront, rightFront, leftBack, rightBack}) {
            motor.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            motor.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            motor.setRunMode(Motor.RunMode.RawPower);
            motor.setInverted(true);
            motor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        }

        drive = new DriveSubsystem(leftFront, rightFront, leftBack, rightBack);
        follower = Constants.createFollower(hardwareMap);
        follower.setStartingPose(sp);

        turr = new Motor(hardwareMap, "turret", Motor.GoBILDA.RPM_1150);
        sub = new Turret(turr, 90);

        follower.startTeleopDrive();

        waitForStart();

        while (opModeIsActive()){
            follower.update();
            RedGoalClose = new Pose(x,y);
            follower.setTeleOpDrive(
                    -gamepad1.left_stick_y,
                    -gamepad1.left_stick_x,
                    -gamepad1.right_stick_x,
                    true
            );

            follower.update();

            Pose pose = follower.getPose();

            angle = Math.toDegrees(Math.atan2(
                    RedGoalClose.getY() - pose.getY(),
                    RedGoalClose.getX() - pose.getX()
            ));

            sub.Update(angle, Math.toDegrees(pose.getHeading()));

            telemetry.addData("Target field angle", angle);
            telemetry.addData("X", pose.getX());
            telemetry.addData("Y", pose.getY());
            telemetry.addData("Heading (deg)", Math.toDegrees(pose.getHeading()));
            telemetry.update();
        }

        drive.stopController();
    }
}
