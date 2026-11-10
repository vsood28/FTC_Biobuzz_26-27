package org.firstinspires.ftc.teamcode.Subsystems.Intake;

import org.firstinspires.ftc.teamcode.Utils.HardwareRobot;

import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.bylazar.configurables.annotations.Configurable;

@Configurable
public class IntakeSubsystem {
    public Motor intake;
    public IntakeSubsystem(Motor intake) {
        this.intake = intake;
    }
    public void setPower(double power){intake.set(power);}
    public double getVelocity(){return intake.getCorrectedVelocity();}
    public double getPosition(){return intake.getCurrentPosition();}
}
