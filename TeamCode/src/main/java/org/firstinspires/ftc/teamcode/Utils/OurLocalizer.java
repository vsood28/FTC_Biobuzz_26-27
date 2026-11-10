//package org.firstinspires.ftc.teamcode.Utils;
//
//import com.pedropathing.geometry.Pose;
//import com.pedropathing.localization.Localizer;
//import com.pedropathing.math.Vector;
//import com.pedropathing.math.MathFunctions;
//import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
//
//import java.util.Objects;
//
//import org.firstinspires.ftc.teamcode.Subsystems.Drive.OdomSubsystem;
//
//public class OurLocalizer implements Localizer {
//
//    public final OdomSubsystem Odom;
//    private Pose startPose;
//    private double previousHeading;
//    private double totalHeading;
////    public GoBildaPinpointDriver pinpoint;
//
//    public OurLocalizer(GoBildaPinpointDriver pinpoint, double x1, double y1, double h){
//        this(new OdomSubsystem(pinpoint, x1,y1,h));
//    }
//
//    public OurLocalizer(OdomSubsystem odom) {
//        Odom = odom;
//        setStartPose(odom.getOdomPose());
//    }
//
//
//    @Override
//    public Pose getPose() {
//        return Odom.getOdomPose();
//    }
//
//    @Override
//    public Pose getVelocity() {
//        return new Pose(Odom.getVx(), Odom.getVy(), Odom.getOmega());
//    }
//
//    @Override
//    public Vector getVelocityVector() {
//        return getVelocity().getAsVector();
//    }
//
//
//    ///idk why pedro does all this rotation shit but its in thier code so imma copy that over
//    @Override
//    public void setStartPose(Pose pose) {
//        if (startPose != null && !Objects.equals(startPose, new Pose())) {
//            Pose currentPose = getPose().rotate(-startPose.getHeading(), false).minus(startPose);
//            setPose(pose.plus(currentPose.rotate(pose.getHeading(), false)));
//        } else {
//            setPose(pose);
//        }
//        startPose = pose;
//    }
//
//    @Override
//    public void setPose(Pose pose) {
//        Odom.setPinpoint(pose.getX(), pose.getY(), pose.getHeading());
//        previousHeading = pose.getHeading();
//    }
//
//    @Override
//    public void update() {
//        Odom.updateOdom();
//        double heading = getPose().getHeading();
//        totalHeading += MathFunctions.getSmallestAngleDifference(heading, previousHeading)
//                * MathFunctions.getTurnDirection(previousHeading, heading);
//        previousHeading = heading;
//    }
//
//    @Override
//    public double getTotalHeading() {
//        return totalHeading;
//    }
//
//    @Override
//    public double getForwardMultiplier() {
//        return Odom.getEncoderY();
//    }
//
//    @Override
//    public double getLateralMultiplier() {
//        return Odom.getEncoderX();
//    }
//
//    @Override
//    public double getTurningMultiplier() {
//        return Odom.getYawScalar();
//    }
//
//    @Override
//    public void resetIMU() throws InterruptedException {
//        Odom.resetPinpoint();
//        previousHeading = getPose().getHeading();
//    }
//
//    @Override
//    public double getIMUHeading() {
//        return Double.NaN;
//    }
//
//    @Override
//    public boolean isNAN() {
//        Pose pose = getPose();
//        return Double.isNaN(pose.getX()) || Double.isNaN(pose.getY())
//                || Double.isNaN(pose.getHeading());
//    }
//}
