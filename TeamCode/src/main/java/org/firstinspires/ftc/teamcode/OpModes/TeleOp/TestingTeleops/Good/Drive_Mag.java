package org.firstinspires.ftc.teamcode.OpModes.TeleOp.TestingTeleops.Good;

import com.acmerobotics.dashboard.config.Config;
import com.arcrobotics.ftclib.controller.PDController;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.bylazar.ftcontrol.panels.configurables.annotations.Configurable;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.Timer;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.Subsystems.CV.ColorSense;
import org.firstinspires.ftc.teamcode.Subsystems.Drive.DriveSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Intake.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Intake.MagSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Outtake.Turret;
import org.firstinspires.ftc.teamcode.Utils.RobotSystem;
import org.firstinspires.ftc.teamcode.Utils.pedroPathing.Constants;

@Configurable
@TeleOp(name = "MAG + DRIVE TEST AHHH")
public class Drive_Mag extends LinearOpMode {
    //initialize hood at top, ha should start at 1, min is around 0.18

    DriveSubsystem drive;
    MagSubsystem mag;

    IntakeSubsystem ik;

    Motor itnake;

    Motor leftFront;
    Motor rightFront;
    Motor leftBack;
    Motor rightBack;
    Motor shooter;
    Servo servo;
    public Servo ha1;
    public Servo ha2;
    public Motor turr;
    public Turret sub;

    boolean lastServo = false;

    Motor m;

    public double pos = 1;
    public PDController pd;
    public static double p = 0.01;
    public static double d = 0.0004;
    public static double vel = 0;
    public static double ha = 1;
    public Timer t;
    public static int pathState;
    public Follower follower;
    //tunable positions
    public static Pose sp = new Pose(5,5,Math.toRadians(90));
    public static Pose end = new Pose(15,15,Math.toRadians(90));
    public boolean lastMacro = false;
    public PathChain macroPath;
    public boolean lastStop = false;

    @Override
    public void runOpMode() throws InterruptedException {
        this.ha1 = hardwareMap.get(Servo.class, "ha1");
        this.ha2 = hardwareMap.get(Servo.class, "ha2");
        shooter = new Motor(hardwareMap, "s1", Motor.GoBILDA.RPM_435);
        leftFront = new Motor(hardwareMap, "lfw", Motor.GoBILDA.RPM_435);
        rightFront = new Motor(hardwareMap, "rfw", Motor.GoBILDA.RPM_435);
        leftBack = new Motor(hardwareMap, "lbw", Motor.GoBILDA.RPM_435);
        rightBack = new Motor(hardwareMap, "rbw", Motor.GoBILDA.RPM_435);
        shooter.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftFront.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightFront.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftBack.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightBack.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shooter.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        leftFront.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightFront.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        leftBack.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightBack.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooter.setRunMode(Motor.RunMode.RawPower);
        leftFront.setRunMode(Motor.RunMode.RawPower);
        rightFront.setRunMode(Motor.RunMode.RawPower);
        leftBack.setRunMode(Motor.RunMode.RawPower);
        rightBack.setRunMode(Motor.RunMode.RawPower);
        shooter.setInverted(false);
        leftFront.setInverted(true);
        rightFront.setInverted(true);
        leftBack.setInverted(true);
        rightBack.setInverted(true);
        shooter.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftFront.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBack.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBack.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        shooter.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        shooter.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        leftFront.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        leftBack.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        rightBack.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);

        servo = hardwareMap.get(Servo.class, "s");
        itnake = new Motor(hardwareMap, "it", Motor.GoBILDA.BARE);
        m = new Motor(hardwareMap, "mg", Motor.GoBILDA.BARE);
        itnake.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        m.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        itnake.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        m.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        itnake.setRunMode(Motor.RunMode.RawPower);
        m.setRunMode(Motor.RunMode.RawPower);

        itnake.setInverted(false);
        m.setInverted(false);

        itnake.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        m.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        turr = new Motor(hardwareMap, "turret", Motor.GoBILDA.RPM_1150);
        sub = new Turret(turr, 90);
        turr.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        this.drive = new DriveSubsystem(leftFront, rightFront, leftBack, rightBack);
        this.ik = new IntakeSubsystem(itnake);
        this.mag = new MagSubsystem(m);
        pd = new PDController(p, d);
        this.t = new Timer();
        reset();
        pathState = 2;
        this.follower = Constants.createFollower(hardwareMap);
        follower.setStartingPose(sp);
        macroPath = follower.pathBuilder()
                .addPath(new BezierLine(sp, end))
                .setLinearHeadingInterpolation(sp.getHeading(), end.getHeading())
                .build();
        //make sure pp is on config
        follower.startTeleopDrive();
        waitForStart();
        while(opModeIsActive()){
            follower.update();
            boolean macro = gamepad1.dpad_down;
            if (macro && !lastMacro) pathState = 0;
            double x = follower.getPose().getX();
            double y = follower.getPose().getY();
            double heading = Math.toDegrees(follower.getHeading());
            telemetry.addData("X", x);
            telemetry.addData("Y", y);
            telemetry.addData("Heading", heading);
            runPath();
            boolean stop = gamepad1.circle;
            if (stop && !lastStop) {
                pathState = 2;
                follower.startTeleopDrive();
            }
            telemetry.addData("Macro", macro);
            lastMacro = macro;
            lastStop = stop;
            telemetry.addData("Path State", pathState);
            telemetry.update();
        }
    }
    public void run(){
        if (gamepad1.left_trigger > 0.1) {
            ik.setPower(gamepad1.left_trigger);
            mag.setPower(-gamepad1.left_trigger);
        } else if (gamepad1.right_trigger > 0.1) {
            ik.setPower(-gamepad1.right_trigger);
            mag.setPower(gamepad1.right_trigger);
        } else {
            ik.setPower(0);
            mag.setPower(0);
        }
        //sub.Update(90, Math.toDegrees(follower.getPose().getHeading()));
        boolean serv = gamepad1.triangle;

        if (serv && !lastServo) {
            pos = pos == 1 ? 0.77 : 1;
        }
        this.mag.setPower(gamepad1.right_trigger);
        servo.setPosition(pos);
        lastServo = serv;

//            if(gamepad1.dpad_up){
//                ik.setPower(gamepad1.left_trigger);
//            }else{
//                ik.setPower(-gamepad1.left_trigger);
//            }
//            this.m.set(gamepad1.right_trigger);
        follower.setTeleOpDrive(
                -gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                -gamepad1.right_stick_x,
                true
        );
        pd.setP(p);
        pd.setD(d);
        double target = vel;
        double current = shooter.getCorrectedVelocity();
        double power = Math.max(-1,Math.min(pd.calculate(current, target), 1));
        double servoPosition = Range.clip(ha, 0, 1);
        shooter.set(power);
        ha1.setPosition(servoPosition);
        ha2.setPosition(1-servoPosition);
        telemetry.update();
    }
    public void runPath() {
        if (pathState == 0) {
            sp = follower.getPose();
            macroPath = follower.pathBuilder()
                    .addPath(new BezierLine(sp, end))
                    .setLinearHeadingInterpolation(
                            sp.getHeading(),
                            end.getHeading()
                    )
                    .build();
            follower.followPath(macroPath);
            pathState = 1;
        }
        else if (pathState == 1) {
            //follower.update();
            if (!follower.isBusy()) {
                if (follower.atPose(end, 2, 2, Math.toRadians(1.2))) {
                    pathState = 2;
                    follower.startTeleopDrive();
                }
            }
        }
        else if (pathState == 2) {
            run();
        }
    }
    public void reset() {
        t.resetTimer();
        pathState = 0;
    }
    public double r(double deg) {return Math.toRadians(deg);}
}
