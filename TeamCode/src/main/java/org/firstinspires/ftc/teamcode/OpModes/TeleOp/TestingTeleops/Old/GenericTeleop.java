//
//
//package org.firstinspires.ftc.teamcode.OpModes.TeleOp;
//
//import org.firstinspires.ftc.teamcode.Subsystems.Drive.OdomSubsystem;
//import org.firstinspires.ftc.teamcode.Utils.HardwareRobot;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//
//import org.firstinspires.ftc.teamcode.Utils.RobotSystem;
//
//public class GenericTeleop extends LinearOpMode {
//
//    RobotSystem robot = new RobotSystem(hardwareMap, this);
//    OdomSubsystem odom;
//
//
//    @Override
//    public void runOpMode() throws InterruptedException {
//        odom = new OdomSubsystem(,0,0,0);
//        waitForStart();
//        telemetry.update();
//        while(opModeIsActive()){
//            odomTelemetry();
//            drive(isMacroRunning());
//        }
//    }
//    public boolean drive(boolean macroRunning){
//        double forward = gamepad1.left_stick_y;
//        double strafe = gamepad1.left_stick_x;
//        double turn = gamepad1.right_stick_x;
//        boolean driving = !(forward == 0 && strafe == 0 && turn == 0);
//        if (!macroRunning){
//            robot.drive.driveRobotCentricReal(
//                    gamepad1.left_stick_x,
//                    -gamepad1.left_stick_y,
//                    gamepad1.right_stick_x
//            );
//        }
//        return driving;
//    }
//    public boolean isMacroRunning(){
//        return false;
//    }
//    public void odomTelemetry(){
//            odom.updateOdom();
//            telemetry.addData("X: ",  odom.getROx1());
//            telemetry.addData("Y: ",  odom.getROy1());
//            telemetry.addData("H: ",  odom.getROh());
//            telemetry.addData("VX: ",  odom.getVx());
//            telemetry.addData("VY: ",  odom.getVy());
//            telemetry.addData("VH: ",  odom.getOmega());
//            telemetry.update();
//    }
//}
