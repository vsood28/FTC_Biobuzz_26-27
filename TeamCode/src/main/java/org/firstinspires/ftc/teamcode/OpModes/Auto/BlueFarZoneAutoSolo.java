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

@Autonomous(name = "BFAutoSolo")
public class BlueFarZoneAutoSolo extends LinearOpMode {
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
                .addPath(new BezierCurve(p.startPoseBF, p.farIntakeFlowerBlueControlPoint, p.farIntakeFlowerBlue))
                .setLinearHeadingInterpolation(p.startPoseBF.getHeading(), p.farIntakeFlowerBlue.getHeading())
                .build();
        this.goToFarTransitionOne = follower.pathBuilder()
                .addPath(new BezierLine(p.farIntakeFlowerBlue, p.farTransitionBlue))
                .setLinearHeadingInterpolation(p.farIntakeFlowerBlue.getHeading(), p.farTransitionBlue.getHeading())
                .build();
        this.goToCloseTransitionOne = follower.pathBuilder()
                .addPath(new BezierLine(p.farTransitionBlue, p.closeTransitionBlue))
                .setLinearHeadingInterpolation(p.farTransitionBlue.getHeading(), p.closeTransitionBlue.getHeading())
                .build();
        this.goToIntakeSide = follower.pathBuilder()
                .addPath(new BezierLine(p.closeTransitionBlue, p.intakeSideBlue))
                .setLinearHeadingInterpolation(p.closeTransitionBlue.getHeading(), p.intakeSideBlue.getHeading())
                .build();
        this.finishIntakeSide = follower.pathBuilder()
                .addPath(new BezierLine(p.intakeSideBlue, p.finishIntakeSideBlue))
                .setLinearHeadingInterpolation(p.intakeSideBlue.getHeading(), p.finishIntakeSideBlue.getHeading())
                .build();
        this.goToFarTransitionTwo = follower.pathBuilder()
                .addPath(new BezierCurve(p.finishIntakeSideBlue, p.intakeSideToFarTransitionControlPointBlue, p.farTransitionBlue))
                .setLinearHeadingInterpolation(p.finishIntakeSideBlue.getHeading(), p.farTransitionBlue.getHeading())
                .build();
        this.goToFlowerTwo = follower.pathBuilder()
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
    boolean pathF5 = true;
    boolean pathF6 = true;
    boolean pathF7 = true;
    boolean pathF8 = true;
    public void autonomousPathUpdate() {
        switch (pathState) {
            case 0:
                if (!follower.isBusy()) {
                    if (follower.atPose(p.startPoseBF,3,3)) {
                        setPathState(1);
                    }
                }
                break;
            case 1:
                if (pathF1) {
                    follower.followPath(goToFlowerOne);
                    pathF1 = false;
                }
                if (follower.atPose(p.farIntakeFlowerBlue,3,3)) {
                    setPathState(2);
                }
                break;
            case 2:
                if (!follower.isBusy()){
                    if (pathF2){
                        follower.followPath(goToFarTransitionOne);
                        pathF2 = false;
                    }
                    if (follower.atPose(p.farTransitionBlue, 3,3)) {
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
                    if(follower.atPose(p.closeTransitionBlue, 3,3)) {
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
                    if (follower.atPose(p.intakeSideBlue, 3,3)) {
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
                    if (follower.atPose(p.finishIntakeSideBlue, 3,3)) {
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
                    if (follower.atPose(p.farTransitionBlue, 3,3)) {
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
                    if (follower.atPose(p.farIntakeFlowerBlue, 3,3)) {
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
                    if (follower.atPose(p.parkBlue, 3,3)) {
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
