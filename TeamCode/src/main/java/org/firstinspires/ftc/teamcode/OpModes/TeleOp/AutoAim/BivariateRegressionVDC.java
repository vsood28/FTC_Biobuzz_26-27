package org.firstinspires.ftc.teamcode.OpModes.TeleOp.AutoAim;
import com.arcrobotics.ftclib.controller.PDController;
import com.arcrobotics.ftclib.controller.PIDController;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.Timer;
import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Subsystems.Drive.DriveSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Intake.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Intake.MagSubsystem;
import org.firstinspires.ftc.teamcode.Utils.RobotSystem;
import org.firstinspires.ftc.teamcode.Utils.pedroPathing.Constants;

@Configurable
@TeleOp(name = "BVRegressionVDC")
public class BivariateRegressionVDC extends LinearOpMode {
    //Hood angle 1: 0 is down, 0.24 is up
    //mag block positions: 0.5 is unblocked, 0.735 is blocked
    //pto: 0.06 is all the way up, and 0.2 is down
    public static boolean lastswitch = false;
    public PDController pd;


    ///sp is 24,24 and its aimed at red close
    public static Pose sp = new Pose(55, 8, Math.toRadians(90)); //robot starts at 90 turret at 0
    public static double x = 58;
    public static double y = 52;

    public static double p = 0.0095;
    public static double d = 0.00014;
    public static double VMAX = 2260;
    public static double PTOUP = 0.06;
    public static double vel = 1300;
    public static double ha1pos = 0.18;
    public static boolean lbw = true;
    public static boolean rbw = true;
    public static boolean lfw = true;
    public static boolean rfw = true;
    public static double var1 = 10;

    public Follower follower;
    public Pose RedGoalClose = new Pose(x,y);
    public double angle;

    public static int pathState;
    public static Pose end = new Pose(sp.getX(),sp.getY(),Math.toRadians(90));
    public boolean lastMacro = false;
    public PathChain macroPath;
    public boolean lastStop = false;
    public static boolean turret = false;
    public static double magp = 0.7;
    public static double intakep = 0.7;
    public boolean shoot = false;
    public RobotSystem robot;

    @Override
    public void runOpMode() throws InterruptedException {
        this.robot = new RobotSystem(hardwareMap, this);
        pd = new PDController(p, d);
        pathState = 2;
        this.follower = Constants.createFollower(hardwareMap);
        follower.setStartingPose(sp);
        macroPath = follower.pathBuilder()
                .addPath(new BezierLine(sp, end))
                .setLinearHeadingInterpolation(sp.getHeading(), end.getHeading())
                .build();
        follower.startTeleopDrive();

        waitForStart();

        while(opModeIsActive()){
            follower.update();
            //Macro
            boolean macro = gamepad1.dpad_right;
            if (macro && !lastMacro) pathState = 0;
            runPath();
            boolean stop = gamepad1.dpad_left;
            if (stop && !lastStop) {
                pathState = 2;
                follower.startTeleopDrive();
            }
            double current =
                    robot.hardwareRobot.shooter.getCorrectedVelocity();

            //Shooting + Intake
            shoot = gamepad1.square;
            if (shoot) {
                robot.hardwareRobot.magBlock.setPosition(0.735);
            }
            double headingDeg = Math.toDegrees(follower.getPose().getHeading());
            // Turret
            Pose pose = follower.getPose();
            if (turret) {
                RedGoalClose = new Pose(x, y);
                angle = Math.atan2(
                        RedGoalClose.getY() - follower.getPose().getY(),
                        RedGoalClose.getX() - follower.getPose().getX()
                );
            }

            // Auto Aim
            double distance = Math.hypot(RedGoalClose.getY() - follower.getPose().getY(), RedGoalClose.getX() - follower.getPose().getX());
            ///uncomment this for auto aim
            autoAim(distance);


            //SHOOTER VELO:
            pd.setP(p);
            pd.setD(d);
            pd.setTolerance(var1);
            double power = Math.max(-1,Math.min(pd.calculate(current, vel), 1));
            robot.hardwareRobot.shooter.set(power);
            //autoAim(distance);


            // Telemetry
            telemetry.addData("Hood servo position", ha1pos);
            //telemetry.addData("Power", power);
            telemetry.addData("Shooter vel", current);
            telemetry.addData("Shooter power", power);
            telemetry.addData("Path State", pathState);
            telemetry.addData("Distance ", distance);
            telemetry.addData("X", follower.getPose().getX());
            telemetry.addData("Y", follower.getPose().getY());
            telemetry.addData("Heading", follower.getHeading());
            telemetry.addData("Heading (deg)", headingDeg);
            telemetry.update();
        }
    }
    public void runPath() {
        // State 1: Initialize Path
        if (pathState == 0) {
            sp = follower.getPose();
            //telemetry.addData("Angle to Goal", angle);
            end = new Pose(80, 15, Math.toRadians(0));
            macroPath = follower.pathBuilder()
                    .addPath(new BezierLine(sp, end))
                    .setLinearHeadingInterpolation(
                            sp.getHeading(),
                            end.getHeading()
                    )
                    .build();
            follower.followPath(macroPath);
            pathState = 1;
        }

        // State 2: Allow Pedro to Finish until at End
        else if (pathState == 1) {
            if (!follower.isBusy()) {
                if (follower.atPose(end, 0, 0, Math.toRadians(1))) {
                    pathState = 2;
                    follower.startTeleopDrive();
                }
            }
        }

        // State 3: Macro disabled and regular drive
        else if (pathState == 2) {
            robot.hardwareRobot.leftFront.setInverted(lfw);
            robot.hardwareRobot.rightFront.setInverted(rfw);
            robot.hardwareRobot.leftBack.setInverted(lbw);
            robot.hardwareRobot.rightBack.setInverted(rbw);
            robot.drive.driveRobotCentricReal(gamepad1.left_stick_x * 0.7, -gamepad1.left_stick_y * 0.7, gamepad1.right_stick_x);
        }
    }
    public void autoAim(double dist) {
        double velocity = 618.16789 + 193.31144 * Math.sqrt(dist) - 10.65028 * dist;
        double velOffset = (velocity) / (1 + robot.shooter.pd.getP()*VMAX);
        double ratio = dist / (robot.hardwareRobot.shooter.getCorrectedVelocity()+velOffset);
        double haRaw = -0.00606848 * dist + 0.269277 + 6.26577 * ratio - 284.87473 * ratio * ratio + 7533.10574 * ratio * ratio * ratio;
        telemetry.addData("Predicted Velocity Offset", velOffset);
        telemetry.addData("Target Velocity auto aim", velocity);
        double angle = Range.clip(haRaw, 0, 0.24);
        robot.hardwareRobot.hood.setPosition(angle);
        double power = Range.clip(
                pd.calculate(
                        robot.hardwareRobot.shooter.getCorrectedVelocity(),
                        velocity
                ),
                -1, 1
        );
        robot.hardwareRobot.shooter.set(power);
    }
    public void reset() {
        pathState = 0;
    }
}

