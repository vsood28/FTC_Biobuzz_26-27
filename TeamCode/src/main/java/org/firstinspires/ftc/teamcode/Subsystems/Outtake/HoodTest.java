package org.firstinspires.ftc.teamcode.Subsystems.Outtake;

import com.bylazar.ftcontrol.panels.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@Configurable
@TeleOp(name = "Servo hood test 11/9")
public class HoodTest extends LinearOpMode {
    public Servo ha1;
    public Servo ha2;
    public static double pos = 1;
    @Override
    public void runOpMode() throws InterruptedException {
        //RIGHT SIDE OF BOT: 1- pos
        //LEFT SIDE: pos
        //MAX POS VALUE: to tune
        //EXPANSION SERVO PORT 3: ha1
        //EXPANSION SERVO PORT 5: ha2
        this.ha1 = hardwareMap.get(Servo.class, "ha1");
        this.ha2 = hardwareMap.get(Servo.class, "ha2");
        waitForStart();
        while (opModeIsActive()) {
            ha1.setPosition(pos);
            ha2.setPosition(1-pos);
        }
    }
}
