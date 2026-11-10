package org.firstinspires.ftc.teamcode.Subsystems.CV;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import java.util.List;

@TeleOp(name = "Tip Test 10/20")
public class TipTest extends LinearOpMode {
    public Limelight3A ll;
    public CVUpper cv;
    boolean last = false;
    @Override
    public void runOpMode() throws InterruptedException {
        this.ll = hardwareMap.get(Limelight3A.class, "limelight");
        ll.start();
        ll.setPollRateHz(100);
        ll.pipelineSwitch(1);
        this.cv = new CVUpper(ll);
        waitForStart();
        while (opModeIsActive()) {
            List<List<Double>> data = cv.process();
            boolean tipped = cv.tipped(data, false, last);
            last = tipped;
            telemetry.addLine("Tipped: " + tipped);
            telemetry.addLine(data.size() + " detections.");
            for (List<Double> d : data) telemetry.addLine("Tag ID " + d.get(0) + " at relative positon (x,y,z) " + d.get(1) + " " + d.get(1) + " " + d.get(2));
            telemetry.update();
        }
    }
}
