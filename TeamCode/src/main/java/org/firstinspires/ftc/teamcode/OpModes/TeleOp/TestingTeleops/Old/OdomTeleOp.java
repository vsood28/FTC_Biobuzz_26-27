//package org.firstinspires.ftc.teamcode.OpModes.TeleOp.TestingTeleops.Old;
//
//import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//
//import org.firstinspires.ftc.teamcode.Subsystems.Drive.OdomSubsystem;
//
//
//@TeleOp(name = "OdomNoPedroTest")
//
//public class OdomTeleOp extends LinearOpMode {
//
//    public OdomSubsystem odom;
//    public GoBildaPinpointDriver pinpoint;
////    public HardwareRobot HR;
//    @Override
//    public void runOpMode() throws InterruptedException {
////        HR = new HardwareRobot(hardwareMap);
//        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");
//        odom = new OdomSubsystem(pinpoint,0,0,0);
//        telemetry.update();
//
//        waitForStart();
//
//        while (opModeIsActive()){
//            odom.updateOdom();
//            telemetry.addData("X: ",  odom.getROx1());
//            telemetry.addData("Y: ",  odom.getROy1());
//            telemetry.addData("H: ",  odom.getROh());
//            telemetry.addData("VX: ",  odom.getVx());
//            telemetry.addData("VY: ",  odom.getVy());
//            telemetry.addData("VH: ",  odom.getOmega());
//            telemetry.update();
//        }
//
//    }
//}
