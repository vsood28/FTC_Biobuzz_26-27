package org.firstinspires.ftc.teamcode.OpModes.TeleOp;

import static org.firstinspires.ftc.teamcode.Utils.pedroPathing.Tuning.follower;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.Timer;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Utils.RobotSystem;
import org.firstinspires.ftc.teamcode.Utils.pedroPathing.Constants;

@Configurable
@TeleOp(name = "Pedro macro testing (viir)")
public class SamplePedroMacros extends LinearOpMode {
    public Timer t;
    public static int pathState;
    public Follower follower;
    //tunable positions
    public static Pose sp = new Pose(0,0,Math.toRadians(0));
    public static Pose end = new Pose(10,10,Math.toRadians(90));
    public boolean lastMacro = false;
    public PathChain macroPath;
    public boolean lastStop = false;

    @Override
    public void runOpMode() throws InterruptedException {
        this.t = new Timer();
        pathState = 2;
        reset();
        this.follower = Constants.createFollower(hardwareMap);
        follower.setStartingPose(sp);
        macroPath = follower.pathBuilder()
                .addPath(new BezierLine(sp, end))
                .setLinearHeadingInterpolation(sp.getHeading(), end.getHeading())
                .build();
        follower.startTeleopDrive();
        waitForStart();
        while (opModeIsActive()) {
            follower.update();
            boolean macro = gamepad1.dpad_down;
            if (macro && !lastMacro) pathState = 0;
            double x = follower.getPose().getX();
            double y = follower.getPose().getY();
            double heading = follower.getHeading();
            telemetry.addData("X", x);
            telemetry.addData("Y", y);
            telemetry.addData("Heading", heading);
            runPath();
            boolean stop = gamepad1.triangle;
            if (stop && !lastStop) {
                pathState = 2;
                follower.startTeleopDrive();
            }
            telemetry.addData("Macro", macro);
            lastMacro = macro;
            lastStop = stop;
            telemetry.addData("Path State", pathState);
            telemetry.update();
        }
    }
    public void runPath() {
        if (pathState == 0) {
            sp = follower.getPose();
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
        else if (pathState == 1) {
            if (!follower.isBusy()) {
                if (follower.atPose(end, 2, 2, Math.toRadians(1.2))) {
                    pathState = 2;
                    follower.startTeleopDrive();
                }
            }
        }
        else if (pathState == 2) {
            follower.setTeleOpDrive(
                    -gamepad1.left_stick_y,
                    -gamepad1.left_stick_x,
                    -gamepad1.right_stick_x,
                    true
            );
        }
    }
    public void reset() {
        t.resetTimer();
        pathState = 0;
    }
    public double r(double deg) {return Math.toRadians(deg);}
}
