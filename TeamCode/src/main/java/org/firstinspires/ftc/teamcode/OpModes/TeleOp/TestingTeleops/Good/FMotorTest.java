package org.firstinspires.ftc.teamcode.OpModes.TeleOp.TestingTeleops.Good;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;

public class FMotorTest extends LinearOpMode {

    public DcMotorEx m;
    public Boolean isPostion;
    @Override
    public void runOpMode() throws InterruptedException {
        m = hardwareMap.get(DcMotorEx.class, "m");
    }
}
