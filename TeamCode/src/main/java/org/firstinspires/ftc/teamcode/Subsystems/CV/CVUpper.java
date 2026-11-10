package org.firstinspires.ftc.teamcode.Subsystems.CV;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;

import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.VisionProcessor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CVUpper {

    public Limelight3A limeLightUpper;
    public CVUpper(Limelight3A limeLightUpper1) {
        limeLightUpper = limeLightUpper1;
    }
    public static List<Integer> farTagsR = Arrays.asList(30,31,32,33);
    public static List<Integer> closeTagsR = Arrays.asList(34,35,36,37);
    public static List<Integer> closeTagsB = Arrays.asList(38,39,40,41);
    public static List<Integer> farTagsB = Arrays.asList(42,43,44,45);
    public boolean tipped(List<List<Double>> data, boolean red, boolean last) {
        double minD = Double.MAX_VALUE;
        int closestTargetId = -1;
        for (List<Double> vals : data) {
            int currentId = vals.get(0).intValue();
            double currentDistance = vals.get(6);
            if (red) {
                if (closeTagsB.contains(currentId) || farTagsB.contains(currentId)) continue;
            } else {
                if (closeTagsR.contains(currentId) || farTagsR.contains(currentId)) continue;
            }
            if (currentDistance < minD) {
                minD = currentDistance;
                closestTargetId = currentId;
            }
        }
        if (red) {
            if (farTagsR.contains(closestTargetId)) return false;
            if (closeTagsR.contains(closestTargetId)) return true;
            return last;
        } else {
            if (farTagsB.contains(closestTargetId)) return false;
            if (closeTagsB.contains(closestTargetId)) return true;
            return last;
        }
    }
    //distance, and only return angle relative to bin
    //d = (fx * W) / w. this gives distance. d = 1719 / w, where w is pixels wide.
    public List<List<Double>> process() {
        List<LLResultTypes.FiducialResult> tags = limeLightUpper.getLatestResult().getFiducialResults();
        List<List<Double>> tagData = new ArrayList<>();
        for (LLResultTypes.FiducialResult tag : tags) {
            List<Double> data;
            int id = tag.getFiducialId();
            double relX = tag.getRobotPoseTargetSpace().getPosition().x;
            double relY = tag.getRobotPoseTargetSpace().getPosition().y;
            double relZ = tag.getRobotPoseTargetSpace().getPosition().z;
            double bearing = tag.getTargetXDegrees();
            //double yaw = tag.getRobotPoseTargetSpace().getOrientation().getYaw(AngleUnit.DEGREES);
            //double pitch = tag.getRobotPoseTargetSpace().getOrientation().getPitch(AngleUnit.DEGREES);
            //double roll = tag.getRobotPoseTargetSpace().getOrientation().getRoll(AngleUnit.DEGREES);
            double fieldX = tag.getRobotPoseFieldSpace().getPosition().x;
            double fieldY = tag.getRobotPoseFieldSpace().getPosition().y;
            double minX = Double.POSITIVE_INFINITY;
            double maxX = Double.NEGATIVE_INFINITY;
            List<List<Double>> corners = tag.getTargetCorners();
            for (List<Double> corner : corners) {
                double xx = corner.get(0);
                minX = Math.min(minX, xx);
                maxX = Math.max(maxX, xx);
            }
            double WidthPixels = maxX - minX;
            //1719 --> 4038.58 for apriltags.
            double distanceInches = 4038.58 / WidthPixels;
            data = Arrays.asList((double)id,relX,relY, relZ, fieldX,fieldY,distanceInches,bearing);
            tagData.add(data);
        }
        TeachingPipeline pipline = new TeachingPipeline();
        VisionPortal vp;
        vp = new VisionPortal.Builder()
                .addProcessor((VisionProcessor) pipline)
                .build();


        return tagData;
    }
}
