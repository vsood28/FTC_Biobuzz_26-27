package org.firstinspires.ftc.teamcode.Subsystems.CV;

import android.util.Pair;

import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Utils.HardwareRobot;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class CVLower {
    public Limelight3A limelightLower;
    static int pipeline = 0;
    public CVLower(Limelight3A limelightLower1) {
        limelightLower = limelightLower1;
        limelightLower.setPollRateHz(50);
        limelightLower.start();
    }
    public void setPipeline(int p){
        pipeline = p;
        limelightLower.pipelineSwitch(p);
    }
    public int getPipeline(){return pipeline;}
    public ProcessResult process() {
        int count = 0;
        double maxdist = -1;
        List<DetectionData> list = new ArrayList<>();
        if (pipeline == 2) {
            List<LLResultTypes.DetectorResult> detections = limelightLower.getLatestResult().getDetectorResults();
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
                DetectionData data = new DetectionData(className, bearing, cf, xp, yp, distanceInches);
                list.add(data);
            }
            double[] centroid = objectCloudCentroid(detections, maxdist);
            return new ProcessResult(count, list, centroid);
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
    public static class DetectionData {
        public String className;
        public double bearing, confidence, xp, yp, distance;

        public DetectionData(String className, double bearing,
                             double confidence, double xp,
                             double yp, double distance) {
            this.className = className;
            this.bearing = bearing;
            this.confidence = confidence;
            this.xp = xp;
            this.yp = yp;
            this.distance = distance;
        }
    }
    public static class ProcessResult {
        public int count;
        public List<DetectionData> detections;
        public double[] centroid;

        public ProcessResult(int count, List<DetectionData> detections,
                             double[] centroid) {
            this.count = count;
            this.detections = detections;
            this.centroid = centroid;
        }
    }
}
