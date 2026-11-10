package org.firstinspires.ftc.teamcode.OpModes.Auto;

import com.pedropathing.geometry.Pose;

public class Positions {
    //close: on the side where it's up
    public Pose startPoseRC = new Pose(56,8,r(90));
    public Pose startPoseRF = new Pose(60,133,r(270));
    public Pose startPoseBC = new Pose(84.5, 133, r(270));
    public Pose startPoseBF = new Pose(82.5,8, r(90));
    public Pose intakeSideRed = new Pose(25,8, r(180));
    public Pose intakeSideBlue = new Pose(120,133, r(0));
    public Pose intakeSideControlRed = new Pose(24,20);
    public Pose intakeSideControlBlue = new Pose(100,120);
    public Pose finishIntakeSideRed = new Pose(10,8, r(180));
    public Pose finishIntakeSideBlue = new Pose(130,133,r(0));
    public Pose parkRed = new Pose(10,100, r(90));
    public Pose parkBlue = new Pose(130,45,r(180));
    public Pose intakeSideToFarTransitionControlPointRed = new Pose(40,50);
    public Pose intakeSideToFarTransitionControlPointBlue = new Pose(110,89);
    public Pose closeTransitionRed = new Pose(30,30, r(90));
    public Pose closeTransitionBlue = new Pose(115,105, r(270));
    public Pose farTransitionRed = new Pose(30, 110, r(270));
    public Pose farTransitionBlue = new Pose(110,30,r(90));
    public Pose farIntakeFlowerRed = new Pose(45,125,r(90));
    public Pose farIntakeFlowerBlue = new Pose(94,13,r(270));
    public Pose closeIntakeFlowerRed = new Pose(16,50, r(180));
    public Pose closeIntakeFlowerBlue = new Pose(128,94,r(0));
    public Pose farIntakeFlowerRedControlPoint = new Pose(64,120);
    public Pose farIntakeFlowerBlueControlPoint = new Pose(50,30);
    public Pose tippedRedHive = new Pose(58,90);
    public Pose redHive = new Pose(58,60);
    public Pose tippedBlueHive = new Pose(84.3, 56);
    public Pose blueHive = new Pose(84.3, 86);

    public double r(double deg){return Math.toRadians(deg);}
}
