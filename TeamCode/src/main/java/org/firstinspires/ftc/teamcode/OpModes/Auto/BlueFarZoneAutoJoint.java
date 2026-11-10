package org.firstinspires.ftc.teamcode.OpModes.Auto;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.Timer;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.robotcore.internal.webserver.FtcUserAgentCategory;
import org.firstinspires.ftc.teamcode.Utils.RobotSystem;
import org.firstinspires.ftc.teamcode.Utils.pedroPathing.Constants;

import java.util.List;
@Autonomous(name = "BFAutoJoint")
public class BlueFarZoneAutoJoint extends LinearOpMode {
    public RobotSystem robot;
    public Positions p = new Positions();
    public int pathState = 0;
    public Timer pathTimer = new Timer();
    public PathChain gotoFarFlower;
    public PathChain goToPark;
    public Follower follower;
    public static List<List<Double>> tagData;
    @Override
    public void runOpMode() throws InterruptedException {
        this.robot = new RobotSystem(hardwareMap, this);
        this.pathTimer.resetTimer();
        this.follower = Constants.createFollower(hardwareMap);
        follower.setPose(p.startPoseRF);
        follower.update();
        buildPaths();
        setPathState(0);
        waitForStart();
        while (opModeIsActive()) {
            follower.update();
            autonomousPathUpdate();
            tagData = robot.cv.cvU.process();
        }
    }
    public void buildPaths() {
        this.gotoFarFlower = follower.pathBuilder()
                .addPath(new BezierCurve(p.startPoseBF, p.farIntakeFlowerBlueControlPoint, p.farIntakeFlowerBlue))
                .setLinearHeadingInterpolation(p.startPoseBF.getHeading(), p.farIntakeFlowerBlue.getHeading())
                .build();
        this.goToPark = follower.pathBuilder()
                .addPath(new BezierLine(p.farIntakeFlowerBlue, p.parkBlue))
                .setLinearHeadingInterpolation(p.farIntakeFlowerBlue.getHeading(), p.parkBlue.getHeading())
                .build();

    }
    boolean pathF1 = true;
    boolean pathF2 = true;
    public void autonomousPathUpdate() {
        switch (pathState) {
            case 0:
                if (!follower.isBusy()) {
                    if (follower.atPose(p.startPoseBF,3,3)) {
                        //impl last
                        if (robot.cv.cvU.tipped(tagData, false, false)) {
                            robot.shooter.shoot();
                            setPathState(1);
                        }
                    }
                }
                break;
            case 1:
                if (pathF1) {
                    follower.followPath(gotoFarFlower);
                    pathF1 = false;
                }
                if (follower.atPose(p.farIntakeFlowerBlue,3,3)) {
                    //robot.intake.set(1)
                    //wait
                    //robot.intake.set(0)
                    //robot.shooter.shoot();
                    setPathState(2);
                }
                break;
            case 2:
                if (pathF2) {
                    follower.followPath(goToPark);
                    pathF2 = false;
                }
                if (follower.atPose(p.parkBlue,3,3)) {
                    setPathState(3);
                }
            case 3:
                break;
        }
    }
    public void setPathState(int pState) {
        pathState = pState;
        pathTimer.resetTimer();
    }
    public double r(double deg){return Math.toRadians(deg);}
}
