package org.firstinspires.ftc.teamcode.Subsystems.CV;

import android.util.Pair;

import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.pedropathing.follower.Follower;

import org.firstinspires.ftc.teamcode.Utils.pedroPathing.Constants;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@TeleOp(name = "ModelTest")
public class DriveToClusterTest extends LinearOpMode {
    public Follower follower;
    public PathChain cluster;
    public PathChain back;
    public static int state = 0;
    public Pose sp = new Pose(0,0,0);
    public Pose centroid = new Pose(0,0,0);
    public Limelight3A ll;
    @Override
    public void runOpMode() throws InterruptedException {
        this.ll = hardwareMap.get(Limelight3A.class, "limelight");
        ll.start();
        ll.setPollRateHz(100);
        ll.pipelineSwitch(2);
        this.follower = Constants.createFollower(hardwareMap);
        this.cluster = follower.pathBuilder()
                .addPath(new BezierLine(sp, centroid))
                .setConstantHeadingInterpolation(sp.getHeading())
                .build();
        this.back = follower.pathBuilder()
                .addPath(new BezierLine(centroid, sp))
                .setConstantHeadingInterpolation(sp.getHeading())
                .build();
        follower.setStartingPose(sp);
        follower.startTeleopDrive();
        follower.update();
        waitForStart();
        while (opModeIsActive()) {
            follower.update();
            double x = follower.getPose().getX();
            double y = follower.getPose().getY();
            double heading = follower.getHeading();
            telemetry.addData("X", x);
            telemetry.addData("Y", y);
            telemetry.addData("Heading", heading);
            telemetry.addData("State", state);
            run();
            telemetry.update();
        }
    }
    public static boolean path = true;
    public static boolean path2 = true;
    public void run() {
        if (state == 0) {
            //search
            follower.setTeleOpDrive(0, 0, 0.3, true);
            CVLower.ProcessResult res = process();
            for (CVLower.DetectionData det : res.detections) {
                telemetry.addLine(det.className + " detected with confidence " + det.confidence);
                telemetry.addLine("Location is at " + det.xp + " X Pixels and " + det.yp + " at distance " + det.distance);
                telemetry.update();
            }
            if (res.count >= 2) state = 1;
            path = true;
            path2 = true;
        }
        else if (state == 1) {
            CVLower.ProcessResult res = process();
            double[] cent = res.centroid;
            double bearing = Math.toRadians(cent[0]);
            double d = cent[2];
            centroid = new Pose(follower.getPose().getX() + d*Math.cos(bearing), follower.getPose().getY() + d*Math.sin(bearing), follower.getHeading() + bearing);
            state = 2;
        }
        else if (state == 2){
            //construct + follow path
            if (path) {
                sp = follower.getPose();
                cluster = follower.pathBuilder()
                        .addPath(new BezierLine(sp, centroid))
                        .setLinearHeadingInterpolation(sp.getHeading(), centroid.getHeading())
                        .build();
                follower.followPath(cluster);
                path = false;
            }
            if (follower.atPose(centroid, 3, 3, Math.toRadians(5))) {
                state = 3;
            }
        }
        else if (state == 3) {
            if (path2) {
                centroid = follower.getPose();
                back = follower.pathBuilder()
                        .addPath(new BezierLine(centroid, sp))
                        .setLinearHeadingInterpolation(centroid.getHeading(), sp.getHeading())
                        .build();
                follower.followPath(back);
                path2 = false;
            }
            if (follower.atPose(sp, 3,3, Math.toRadians(5)) || follower.atParametricEnd()) {
                state = 1;
            }
        }
    }
    public CVLower.ProcessResult process() {
        int count = 0;
        double maxdist = -1;
        List<CVLower.DetectionData> list = new ArrayList<>();
        if (ll.getStatus().getPipelineIndex() == 2) {
            List<LLResultTypes.DetectorResult> detections = ll.getLatestResult().getDetectorResults();
            for (LLResultTypes.DetectorResult detection : detections) {
                String className = detection.getClassName();
                double bearing = detection.getTargetXDegrees();
                double cf = detection.getConfidence();
                double xp = detection.getTargetXPixels();
                double yp = detection.getTargetYPixels();
                count++;
                //d = (fx * W) / w. this gives distance. d = 1719 / w, where w is pixels wide.
                List<List<Double>> corners = detection.getTargetCorners();
                double minX = Double.POSITIVE_INFINITY;
                double maxX = Double.NEGATIVE_INFINITY;
                for (List<Double> corner : corners) {
                    double xx = corner.get(0);
                    minX = Math.min(minX, xx);
                    maxX = Math.max(maxX, xx);
                }
                double ballWidthPixels = maxX - minX;
                double distanceInches = 1719.0 / ballWidthPixels;
                maxdist = Math.max(maxdist, distanceInches);
                CVLower.DetectionData data = new CVLower.DetectionData(className, bearing, cf, xp, yp, distanceInches);
                list.add(data);
            }
            double[] centroid = objectCloudCentroid(detections, maxdist);
            return new CVLower.ProcessResult(count, list, centroid);
        }
        return null;
    }
    public double[] objectCloudCentroid(List<LLResultTypes.DetectorResult> detections, double md) {
        double centroidX = 0;
        int cnt = 0;
        double centroidY = 0;
        for (LLResultTypes.DetectorResult obj : detections) {
            centroidX += obj.getTargetXDegrees();
            centroidY += obj.getTargetYPixels();
            cnt++;
        }
        if (cnt == 0){
            centroidX = 0;
            centroidY = 0;
        } else {
            centroidX /= cnt;
            centroidY /= cnt;
        }
        return new double[]{centroidX, centroidY, md};
    }
}
