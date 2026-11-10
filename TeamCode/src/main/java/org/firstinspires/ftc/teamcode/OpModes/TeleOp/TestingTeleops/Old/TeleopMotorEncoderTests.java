//package org.firstinspires.ftc.teamcode.OpModes.TeleOp.TestingTeleops.Old;
//
//import com.bylazar.ftcontrol.panels.Panels;
//import com.bylazar.ftcontrol.panels.configurables.annotations.Configurable;
//import com.bylazar.ftcontrol.panels.integration.TelemetryManager;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.DcMotorEx;
//@Configurable
//@TeleOp(name = "Motor Encoder Test", group = "Tests")
//public class TeleopMotorEncoderTests extends LinearOpMode {
//    public DcMotorEx Motor;
//
//    // Ticks per revolution of the mechanism being measured, including gearing.
//    // Example only: replace with your motor/mechanism's actual value.
//    public static double CPR = 1425.1;
//    public static double targetDeg = 0.0;
//    public static double maxPower = 0.2;
//    public static boolean enabled = false;
//
//    public double currentTicks;
//    public double currentDeg;
//
//    @Override
//    public void runOpMode() throws InterruptedException {
//        TelemetryManager panels = Panels.getTelemetry();
//        Motor = hardwareMap.get(DcMotorEx.class, "M");
//        enabled = false;
//        Motor.setPower(0);
//        Motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        // The starting physical position becomes zero degrees each time INIT runs.
//        Motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        Motor.setTargetPosition(0);
//        Motor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//
//        panels.update(telemetry);
//        waitForStart();
//
//        try {
//            while (opModeIsActive()) {
//                double cpr = CPR;
//                double target = targetDeg;
//                double power = maxPower;
//                boolean validCpr = Double.isFinite(cpr) && cpr > 0;
//                double requestedTicks = validCpr ? target * cpr / 360.0 : Double.NaN;
//                boolean valid = validCpr && Double.isFinite(target)
//                        && Double.isFinite(requestedTicks)
//                        && requestedTicks >= Integer.MIN_VALUE
//                        && requestedTicks <= Integer.MAX_VALUE
//                        && Double.isFinite(power) && power >= 0 && power <= 1;
//
//                if (enabled && valid) {
//                    Motor.setTargetPosition((int) Math.round(requestedTicks));
//                    Motor.setPower(power);
//                } else {
//                    Motor.setPower(0);
//                }
//
//                currentTicks = Motor.getCurrentPosition();
//                currentDeg = validCpr ? currentTicks * 360.0 / cpr : Double.NaN;
//
//                panels.debug("Enabled: " + enabled + " | Settings valid: " + valid);
//                panels.debug("CPR: " + cpr);
//                panels.debug("Target degrees: " + target);
//                panels.debug("Requested target ticks: " + requestedTicks);
//                panels.debug("Current ticks: " + currentTicks);
//                panels.debug("Current degrees: " + currentDeg);
//                panels.debug("Error degrees: " + (target - currentDeg));
//                panels.debug("Applied power: " + Motor.getPower());
//                panels.graph("current_ticks", currentTicks);
//                if (Double.isFinite(target)) panels.graph("target_deg", target);
//                if (Double.isFinite(currentDeg)) panels.graph("current_deg", currentDeg);
//                panels.update(telemetry);
//                sleep(20);
//            }
//        } finally {
//            Motor.setPower(0);
//            enabled = false;
//        }
//    }
//}