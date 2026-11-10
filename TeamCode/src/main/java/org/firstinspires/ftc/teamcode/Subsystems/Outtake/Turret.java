package org.firstinspires.ftc.teamcode.Subsystems.Outtake;

import com.arcrobotics.ftclib.controller.PDController;
import com.arcrobotics.ftclib.controller.PIDController;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.bylazar.ftcontrol.panels.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.Range;

public class Turret {


    /// WHEN U INNITILIZE THE TURRET HAS TO START AT 0 DEG AND THE ROBOT HAS TO BE 90 DEG

    public PIDController pid;
    public static double p = 0.0055;
    public static double i = 0.00;
    public static double d = 0.00002;

    public Motor Turret;

    public final double ticksPerRev = 145.1 * (164.0 / 16.0);
    public final double degPerTick = 360.0 / ticksPerRev;

    public double Upper = 957 * degPerTick;  // +231.65°
    public double Lower = -625 * degPerTick; // -151.28°
    public double currentTurretPost;
    private final double initialRobotPose;
    public double Differnce;

    public Turret(Motor tr, double initialRobotPose) {
        pid = new PIDController(p,i, d);
        this.initialRobotPose = initialRobotPose;
        Turret = tr;
        Turret.motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        Turret.motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        Turret.setRunMode(Motor.RunMode.RawPower);
        Turret.setInverted(true);
        Turret.motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Turret.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        Turret.set(0);
    }

    public void Update(double targetForShooter, double CurrentRobot) {
        double current = getMotorPos();
        double want = targetForShooter - (CurrentRobot - initialRobotPose);
        want = ((want + 180) % 360 + 360) % 360 - 180;
        double selected = want;
        double closest = Double.POSITIVE_INFINITY;

        for (double option : new double[]{want - 360, want, want + 360}) {
            if (option >= Lower && option <= Upper) {
                double distance = Math.abs(option - current);

                if (distance < closest) {
                    closest = distance;
                    selected = option;
                }
            }
        }

        Differnce = selected - current;
        setMotorPos(selected);
    }

    public double getMotorPos() {
        currentTurretPost = -Turret.getCurrentPosition() * degPerTick;
        return currentTurretPost;
    }

    public void setMotorPos(double target) {
        double power = pid.calculate(
                Turret.getCurrentPosition(),
                -target / degPerTick
        );

        Turret.set(Range.clip(power, -1, 1));
    }


    public void shoot() {}
}