package org.firstinspires.ftc.teamcode.Utils;

import com.arcrobotics.ftclib.hardware.ServoEx;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

public class HardwareRobot {
    public final Motor leftBack;
    public final Motor leftFront;
    public final Motor rightBack;
    public final Motor rightFront;



    public final Motor intake;
    public final Motor magazine;
    public final Servo brakePad;
    public final GoBildaPinpointDriver pinpoint;
    public final Limelight3A limelightUpper;
    public final Limelight3A limelightLower;
    public final ColorSensor cs;
    public final Motor turret;
    public final Motor shooter;
    public final Servo hood;
    public final Servo magBlock;

    public HardwareRobot(HardwareMap hardwareMap) {
        leftFront = new Motor(hardwareMap, "leftFront", Motor.GoBILDA.RPM_312);
        rightFront = new Motor(hardwareMap, "rightFront", Motor.GoBILDA.RPM_312);
        leftBack = new Motor(hardwareMap, "leftBack", Motor.GoBILDA.RPM_312);
        rightBack = new Motor(hardwareMap, "rightBack", Motor.GoBILDA.RPM_312);
        shooter = new Motor(hardwareMap, "shooter", Motor.GoBILDA.RPM_1620);
        turret = new Motor(hardwareMap, "turret", Motor.GoBILDA.RPM_1620);

        intake = new Motor(hardwareMap, "intake", Motor.GoBILDA.RPM_312);
        magazine = new Motor(hardwareMap, "magazine", Motor.GoBILDA.RPM_312);

        leftFront.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightFront.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftBack.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightBack.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        intake.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        magazine.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shooter.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turret.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);


        leftFront.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightFront.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        leftBack.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightBack.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intake.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        magazine.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooter.motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        leftFront.setRunMode(Motor.RunMode.RawPower);
        rightFront.setRunMode(Motor.RunMode.RawPower);
        leftBack.setRunMode(Motor.RunMode.RawPower);
        rightBack.setRunMode(Motor.RunMode.RawPower);
        intake.setRunMode(Motor.RunMode.RawPower);
        magazine.setRunMode(Motor.RunMode.RawPower);
        shooter.setRunMode(Motor.RunMode.RawPower);

        leftFront.setInverted(true);
        rightFront.setInverted(true);
        leftBack.setInverted(true);
        rightBack.setInverted(true);
        intake.setInverted(true);
        magazine.setInverted(true);
        shooter.setInverted(true);

        leftFront.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBack.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBack.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intake.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        magazine.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        shooter.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        leftFront.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        leftBack.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        rightBack.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        intake.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        magazine.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        shooter.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);

        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");
        limelightUpper = hardwareMap.get(Limelight3A.class, "limelightUpper");
        limelightLower = hardwareMap.get(Limelight3A.class, "limelightLower");
        cs = hardwareMap.get(ColorSensor.class, "colorSensor");

        hood = hardwareMap.get(Servo.class, "hood");
        brakePad = hardwareMap.get(Servo.class, "brakePad");
        magBlock = hardwareMap.get(Servo.class, "magBlock");
    }
}
