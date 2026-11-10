//package org.firstinspires.ftc.teamcode.OpModes.TeleOp.TestingTeleops.Old;
//
//import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.pedropathing.geometry.Pose;
//
//import org.firstinspires.ftc.teamcode.Subsystems.Drive.OdomSubsystem;
//import org.firstinspires.ftc.teamcode.Utils.OurLocalizer;
//
//@TeleOp(name = "OdomWithPedroTest")
//public class OdomWithPedroTest extends LinearOpMode {
//    public OdomSubsystem odom;
//    public GoBildaPinpointDriver pinpoint;
//    public OurLocalizer localizer;
//
//    @Override
//    public void runOpMode() throws InterruptedException {
////        HR = new HardwareRobot(hardwareMap);
//        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");
//        odom = new OdomSubsystem(pinpoint, 0, 0, 0);
//        localizer = new OurLocalizer(odom);
//        telemetry.update();
//
//        waitForStart();
//
//        while (opModeIsActive()) {
//            localizer.update();
//            Pose pose = localizer.getPose();
//            Pose velocity = localizer.getVelocity();
//            telemetry.addData("X: ", pose.getX());
//            telemetry.addData("Y: ", pose.getY());
//            telemetry.addData("H: ", pose.getHeading());
//            telemetry.addData("VX: ", velocity.getX());
//            telemetry.addData("VY: ", velocity.getY());
//            telemetry.addData("VH: ", velocity.getHeading());
//            telemetry.addData("Total heading: ", localizer.getTotalHeading());
//            telemetry.update();
//        }
//    }
//}
