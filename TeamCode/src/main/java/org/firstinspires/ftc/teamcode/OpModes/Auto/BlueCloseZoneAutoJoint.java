package org.firstinspires.ftc.teamcode.OpModes.Auto;

import com.bylazar.ftcontrol.panels.configurables.annotations.Configurable;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.Timer;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Utils.RobotSystem;
import org.firstinspires.ftc.teamcode.Utils.pedroPathing.Constants;
@Configurable
@Autonomous(name = "BCAutoJoint")
public class BlueCloseZoneAutoJoint extends LinearOpMode {
    public RobotSystem robot;
    public Positions p = new Positions();
    public static int pathState = 0;
    public Timer pathTimer = new Timer();
    public PathChain intakeOne;
    public PathChain finishIntakeOne;
    public PathChain goToFarTransition;
    public PathChain goToIntakeFlower;
    public PathChain goToPark;
    public Follower follower;
    @Override
    public void runOpMode() throws InterruptedException {
        this.pathTimer.resetTimer();
        this.follower = Constants.createFollower(hardwareMap);
        follower.setPose(p.startPoseBC);
        follower.update();
        buildPaths();
        setPathState(0);
        waitForStart();
        while (opModeIsActive()) {
            follower.update();
            autonomousPathUpdate();
        }
    }
    public void buildPaths() {
        this.intakeOne = follower.pathBuilder()
                .addPath(new BezierCurve(p.startPoseBC, p.intakeSideControlBlue, p.intakeSideBlue))
                .setLinearHeadingInterpolation(p.startPoseBC.getHeading(), p.intakeSideBlue.getHeading())
                .build();
        this.finishIntakeOne = follower.pathBuilder()
                .addPath(new BezierLine(p.intakeSideBlue, p.finishIntakeSideBlue))
                .setLinearHeadingInterpolation(p.intakeSideBlue.getHeading(), p.finishIntakeSideBlue.getHeading())
                .build();
        this.goToFarTransition = follower.pathBuilder()
                .addPath(new BezierLine(p.finishIntakeSideBlue, p.farTransitionBlue))
                .setLinearHeadingInterpolation(p.finishIntakeSideBlue.getHeading(), p.farTransitionBlue.getHeading())
                .build();
        this.goToIntakeFlower = follower.pathBuilder()
                .addPath(new BezierLine(p.farTransitionBlue, p.farIntakeFlowerBlue))
                .setLinearHeadingInterpolation(p.farTransitionBlue.getHeading(), p.farIntakeFlowerBlue.getHeading())
                .build();
        this.goToPark = follower.pathBuilder()
                .addPath(new BezierLine(p.farIntakeFlowerBlue, p.parkBlue))
                .setLinearHeadingInterpolation(p.farIntakeFlowerBlue.getHeading(), p.parkBlue.getHeading())
                .build();
    }
    boolean pathF1 = true;
    boolean pathF2 = true;
    boolean pathF3 = true;
    boolean pathF4 = true;
    public void autonomousPathUpdate() {
        switch (pathState) {
            case 0:
                if (!follower.isBusy()) {
                    if (follower.atPose(p.startPoseBC,3,3)) {
                        //robot.shooter.shoot();
                        setPathState(1);
                    }
                }
                break;
            case 1:
                if (pathF1) {
                    follower.followPath(intakeOne);
                    pathF1 = false;
                }
                if (follower.atPose(p.intakeSideBlue,3,3)) {
                    setPathState(2);
                }
                break;
            case 2:
                if (!follower.isBusy()){
                    if (pathF2){
                        //robot.intake.set(1);
                        follower.followPath(finishIntakeOne);
                        pathF2 = false;
                    }
                    if (follower.atPose(p.finishIntakeSideBlue, 3,3)) {
                        //robot.intake.set(0);
                        setPathState(3);
                    }
                }
                break;
            case 3:
                if (!follower.isBusy()){
                    if (pathF3){
                        follower.followPath(goToFarTransition, true);
                        pathF3 = false;
                    }
                    if(follower.atPose(p.farTransitionBlue, 3,3)) {
                        //robot.shooter.shoot();
                        setPathState(5);
                    }
                }
                break;
            case 5:
                if (!follower.isBusy()) {
                    if (pathF4) {
                        follower.followPath(goToPark);
                        pathF4 = false;
                    }
                    if (follower.atPose(p.parkBlue, 3,3)) {
                        setPathState(6);
                    }
                }
            case 6:
                break;
        }
    }
    public void setPathState(int pState) {
        pathState = pState;
        pathTimer.resetTimer();
    }
    public double r(double deg){return Math.toRadians(deg);}
}
