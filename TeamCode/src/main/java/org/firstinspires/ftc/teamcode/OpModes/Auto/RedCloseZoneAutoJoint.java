package org.firstinspires.ftc.teamcode.OpModes.Auto;

import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.Timer;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Utils.RobotSystem;
import org.firstinspires.ftc.teamcode.Utils.pedroPathing.Constants;

@Autonomous(name = "RCAutoJoint")
public class RedCloseZoneAutoJoint extends LinearOpMode {
    public Positions p = new Positions();
    public int pathState = 0;
    public Timer pathTimer = new Timer();
    public PathChain intakeOne;
    public PathChain finishIntakeOne;
    public PathChain goToFarTransition;
    public PathChain goToIntakeFlower;
    public PathChain goToPark;
    public Servo servo;
    public Motor itnake;
    public Servo hood;
    public Motor m;
    public Follower follower;
    @Override
    public void runOpMode() throws InterruptedException {
        servo = hardwareMap.get(Servo.class, "s");
        itnake = new Motor(hardwareMap, "it", Motor.GoBILDA.BARE);
        m = new Motor(hardwareMap, "mg", Motor.GoBILDA.BARE);
        hood = hardwareMap.get(Servo.class, "ha");
        itnake.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        m.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        itnake.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        m.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        itnake.setRunMode(Motor.RunMode.RawPower);
        m.setRunMode(Motor.RunMode.RawPower);

        itnake.setInverted(false);
        m.setInverted(false);

        itnake.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        m.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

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
        this.intakeOne = follower.pathBuilder()
                .addPath(new BezierCurve(p.startPoseRC, p.intakeSideControlRed, p.intakeSideRed))
                .setLinearHeadingInterpolation(p.startPoseRC.getHeading(), p.intakeSideRed.getHeading())
                .build();
        this.finishIntakeOne = follower.pathBuilder()
                .addPath(new BezierLine(p.intakeSideRed, p.finishIntakeSideRed))
                .setLinearHeadingInterpolation(p.intakeSideRed.getHeading(), p.finishIntakeSideRed.getHeading())
                .build();
        this.goToFarTransition = follower.pathBuilder()
                .addPath(new BezierLine(p.finishIntakeSideRed, p.farTransitionRed))
                .setLinearHeadingInterpolation(p.finishIntakeSideRed.getHeading(), p.farTransitionRed.getHeading())
                .build();
        this.goToIntakeFlower = follower.pathBuilder()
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
    public void autonomousPathUpdate() {
        switch (pathState) {
            case 0:
                if (!follower.isBusy()) {
                    if (follower.atPose(p.startPoseRC,3,3)) {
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
                if (follower.atPose(p.intakeSideRed,3,3)) {
                    itnake.set(0.5);
                    m.set(-0.5);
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
                    if (follower.atPose(p.finishIntakeSideRed, 3,3)) {
                        //robot.intake.set(0);
                        itnake.set(0);
                        m.set(0);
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
                    if(follower.atPose(p.farTransitionRed, 3,3)) {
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
                    if (follower.atPose(p.parkRed, 3,3)) {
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
