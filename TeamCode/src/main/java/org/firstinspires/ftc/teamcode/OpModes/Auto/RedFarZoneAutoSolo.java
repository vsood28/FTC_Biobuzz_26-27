package org.firstinspires.ftc.teamcode.OpModes.Auto;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.Timer;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Utils.RobotSystem;
import org.firstinspires.ftc.teamcode.Utils.pedroPathing.Constants;

@Autonomous(name = "RFAutoSolo")
public class RedFarZoneAutoSolo extends LinearOpMode {
    public RobotSystem robot;
    public Positions p = new Positions();
    public int pathState = 0;
    public Timer pathTimer = new Timer();
    public PathChain goToFlowerOne;
    public PathChain goToFarTransitionOne;
    public PathChain goToCloseTransitionOne;
    public PathChain goToIntakeSide;
    public PathChain finishIntakeSide;
    public PathChain goToPark;
    public PathChain goToFarTransitionTwo;
    public PathChain goToFlowerTwo;
    public Follower follower;
    @Override
    public void runOpMode() throws InterruptedException {
        this.robot = new RobotSystem(hardwareMap, this);
        this.pathTimer.resetTimer();
        this.follower = Constants.createFollower(hardwareMap);
        follower.setPose(p.startPoseRC);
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
        this.goToFlowerOne = follower.pathBuilder()
                .addPath(new BezierCurve(p.startPoseRF, p.farIntakeFlowerRedControlPoint, p.farIntakeFlowerRed))
                .setLinearHeadingInterpolation(p.startPoseRF.getHeading(), p.farIntakeFlowerRed.getHeading())
                .build();
        this.goToFarTransitionOne = follower.pathBuilder()
                .addPath(new BezierLine(p.farIntakeFlowerRed, p.farTransitionRed))
                .setLinearHeadingInterpolation(p.farIntakeFlowerRed.getHeading(), p.farTransitionRed.getHeading())
                .build();
        this.goToCloseTransitionOne = follower.pathBuilder()
                .addPath(new BezierLine(p.farTransitionRed, p.closeTransitionRed))
                .setLinearHeadingInterpolation(p.farTransitionRed.getHeading(), p.closeTransitionRed.getHeading())
                .build();
        this.goToIntakeSide = follower.pathBuilder()
                .addPath(new BezierLine(p.closeTransitionRed, p.intakeSideRed))
                .setLinearHeadingInterpolation(p.closeTransitionRed.getHeading(), p.intakeSideRed.getHeading())
                .build();
        this.finishIntakeSide = follower.pathBuilder()
                .addPath(new BezierLine(p.intakeSideRed, p.finishIntakeSideRed))
                .setLinearHeadingInterpolation(p.intakeSideRed.getHeading(), p.finishIntakeSideRed.getHeading())
                .build();
        this.goToFarTransitionTwo = follower.pathBuilder()
                .addPath(new BezierCurve(p.finishIntakeSideRed, p.intakeSideToFarTransitionControlPointRed, p.farTransitionRed))
                .setLinearHeadingInterpolation(p.finishIntakeSideRed.getHeading(), p.farTransitionRed.getHeading())
                .build();
        this.goToFlowerTwo = follower.pathBuilder()
                .addPath(new BezierLine(p.farTransitionRed, p.farIntakeFlowerRed))
                .setLinearHeadingInterpolation(p.farTransitionRed.getHeading(), p.farIntakeFlowerRed.getHeading())
                .build();
        this.goToPark = follower.pathBuilder()
                .addPath(new BezierLine(p.farIntakeFlowerRed, p.parkRed))
                .setLinearHeadingInterpolation(p.farIntakeFlowerRed.getHeading(), p.parkRed.getHeading())
                .build();
    }
    boolean pathF1 = true;
    boolean pathF2 = true;
    boolean pathF3 = true;
    boolean pathF4 = true;
    boolean pathF5 = true;
    boolean pathF6 = true;
    boolean pathF7 = true;
    boolean pathF8 = true;
    public void autonomousPathUpdate() {
        switch (pathState) {
            case 0:
                if (!follower.isBusy()) {
                    if (follower.atPose(p.startPoseRF,3,3)) {
                        setPathState(1);
                    }
                }
                break;
            case 1:
                if (pathF1) {
                    follower.followPath(goToFlowerOne);
                    pathF1 = false;
                }
                if (follower.atPose(p.farIntakeFlowerRed,3,3)) {
                    setPathState(2);
                }
                break;
            case 2:
                if (!follower.isBusy()){
                    if (pathF2){
                        follower.followPath(goToFarTransitionOne);
                        pathF2 = false;
                    }
                    if (follower.atPose(p.farTransitionRed, 3,3)) {
                        setPathState(3);
                    }
                }
                break;
            case 3:
                if (!follower.isBusy()){
                    if (pathF3){
                        follower.followPath(goToCloseTransitionOne, true);
                        pathF3 = false;
                    }
                    if(follower.atPose(p.closeTransitionRed, 3,3)) {
                        robot.shooter.shoot();
                        setPathState(4);
                    }
                }
                break;
            case 4:
                if (!follower.isBusy()) {
                    if (pathF4) {
                        follower.followPath(goToIntakeSide);
                        pathF4 = false;
                    }
                    if (follower.atPose(p.intakeSideRed, 3,3)) {
                        //robot.intake.set(1);
                        setPathState(5);
                    }
                }
            case 5:
                if (!follower.isBusy()) {
                    if (pathF5) {
                        follower.followPath(finishIntakeSide);
                        pathF5 = false;
                    }
                    if (follower.atPose(p.finishIntakeSideRed, 3,3)) {
                        //robot.intake.set(0)
                        setPathState(6);
                    }
                }
            case 6:
                if (!follower.isBusy()) {
                    if (pathF6) {
                        follower.followPath(goToFarTransitionTwo);
                        pathF6 = false;
                    }
                    if (follower.atPose(p.farTransitionRed, 3,3)) {
                        robot.shooter.shoot();
                        setPathState(7);
                    }
                }
            case 7:
                if (!follower.isBusy()) {
                    if (pathF7) {
                        follower.followPath(goToFlowerTwo);
                        pathF7 = false;
                    }
                    if (follower.atPose(p.farIntakeFlowerRed, 3,3)) {
                        //robot.intake.set(1)
                        //wait
                        //robot.intake.set(0)
                        robot.shooter.shoot();
                        setPathState(8);
                    }
                }
            case 8:
                if (!follower.isBusy()) {
                    if (pathF8) {
                        follower.followPath(goToPark);
                        pathF8 = false;
                    }
                    if (follower.atPose(p.parkRed, 3,3)) {
                        setPathState(8);
                    }
                }
        }
    }
    public void setPathState(int pState) {
        pathState = pState;
        pathTimer.resetTimer();
    }
    public double r(double deg){return Math.toRadians(deg);}
}
