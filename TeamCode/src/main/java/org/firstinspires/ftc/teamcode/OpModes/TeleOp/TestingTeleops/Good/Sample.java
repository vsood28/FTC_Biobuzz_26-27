package org.firstinspires.ftc.teamcode.OpModes.TeleOp.TestingTeleops.Good;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Utils.RobotSystem;

public class Sample extends LinearOpMode {

    RobotSystem robot = new RobotSystem(hardwareMap, this);
    @Override
    public void runOpMode() throws InterruptedException {
        waitForStart();
        while(opModeIsActive()){
            robot.drive.driveRobotCentricReal(
                    gamepad1.left_stick_x,
                    -gamepad1.left_stick_y,
                    gamepad1.right_stick_x
            );
        }
    }

}
