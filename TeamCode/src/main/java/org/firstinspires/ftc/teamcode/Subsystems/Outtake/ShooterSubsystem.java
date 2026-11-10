package org.firstinspires.ftc.teamcode.Subsystems.Outtake;

import com.arcrobotics.ftclib.controller.PDController;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Utils.HardwareRobot;

import java.io.CharArrayWriter;

public class ShooterSubsystem {

    public final DcMotorEx shooter;
    public final Servo phi;
    public final PDController pd;

    public static double p = 0.005;
    public static double d = 0.0004;

    public double MaxPhi = 0.3; // Tune
    public double Minphi = 0.0; // Tune

    public ShooterSubsystem(DcMotorEx shooter, Servo phi) {
        this.shooter = shooter;
        this.phi = phi;
        this.pd = new PDController(p, d);
    }
    public void setShooterVelocity(double targetVelocity) {
        double raw = pd.calculate(shooter.getVelocity(), targetVelocity);
        double power = Math.max(-1.0, Math.min(raw, 1.0));
        shooter.setPower(power);
    }

    public void update(double distance) {
        double targetVelocity = VeloRequiredRegression(distance);
        double angle = AngleRequired(targetVelocity); ///this might be angle = angleRequired(shooter.getVelocity());

        setShooterVelocity(targetVelocity);

        angle = Math.max(Minphi, Math.min(angle, MaxPhi));
        phi.setPosition(angle);
    }

    public double VeloRequiredRegression(double distance){
        //whtvr the regression equation is
        return distance*2;
    }

    public double AngleRequired(double power){
        //whtvr the regression equation is
        return power*2;
    }
    public void shoot(){}
}
