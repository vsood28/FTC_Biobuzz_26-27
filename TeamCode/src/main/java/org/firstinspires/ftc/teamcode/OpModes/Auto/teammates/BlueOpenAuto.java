package org.firstinspires.ftc.teamcode.OpModes.Auto.teammates;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;


import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

//robot should be placed as marked by X, such that by driving forward it will enter its loading zone
//
// +------+
// |      |
// |]     |
// |  OO  |
// |  OO  |
// |     [|
// |     X|
// +------+
//
@Autonomous(name="Blue auto")
public class BlueOpenAuto extends LinearOpMode{
    public Motor leftBack;
    public Motor leftFront;
    public Motor rightBack;
    public Motor rightFront;

    @Override
    public void runOpMode() throws InterruptedException {
        setup();
        waitForStart();
        //forward for a tiny bit
        driveRobotCentricPowers(0.0, 0.2, 0);
        sleep(1000);
        stopmotors();
        while(opModeIsActive()){};
    }

    public void setup(){
        leftFront = new Motor(hardwareMap, "leftFront", Motor.GoBILDA.RPM_312);
        rightFront = new Motor(hardwareMap, "rightFront", Motor.GoBILDA.RPM_312);
        leftBack = new Motor(hardwareMap, "leftBack", Motor.GoBILDA.RPM_312);
        rightBack = new Motor(hardwareMap, "rightBack", Motor.GoBILDA.RPM_312);

        leftFront.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightFront.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftBack.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightBack.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        leftFront.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightFront.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        leftBack.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightBack.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        leftFront.setRunMode(Motor.RunMode.RawPower);
        rightFront.setRunMode(Motor.RunMode.RawPower);
        leftBack.setRunMode(Motor.RunMode.RawPower);
        rightBack.setRunMode(Motor.RunMode.RawPower);

        leftFront.setInverted(true);
        rightFront.setInverted(true);
        leftBack.setInverted(true);
        rightBack.setInverted(true);

        leftFront.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBack.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBack.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        leftFront.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        leftBack.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        rightBack.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);

    }
    public void driveRobotCentricPowers(double strafe, double forward, double turn) {
        leftFront.set   (forward+strafe+turn);
        rightFront.set  (forward-strafe-turn);
        leftBack.set    (forward-strafe+turn);
        rightBack.set   (forward+strafe-turn);
    }
    public void stopmotors(){
        leftFront.stopMotor();
        leftBack.stopMotor();
        rightFront.stopMotor();
        rightBack.stopMotor();

    }
//    private void normalize(double[] wheelSpeeds) {
//        double maxMagnitude = Math.abs(wheelSpeeds[0]);
//        for (int i = 1; i < wheelSpeeds.length; i++) {
//            double temp = Math.abs(wheelSpeeds[i]);
//            if (maxMagnitude < temp) {
//                maxMagnitude = temp;
//            }
//        }
//        if (maxMagnitude > 1) {
//            for (int i = 0; i < wheelSpeeds.length; i++) {
//                wheelSpeeds[i] = (wheelSpeeds[i] / maxMagnitude);
//            }
//        }
//
//    }

}
