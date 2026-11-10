package org.firstinspires.ftc.teamcode.Subsystems.Intake;

import org.firstinspires.ftc.teamcode.Utils.HardwareRobot;

import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.bylazar.configurables.annotations.Configurable;

@Configurable
public class MagSubsystem{
    public Motor mag;
    public MagSubsystem(Motor mag){
        this.mag = mag;
    }
    public void setPower(double power){
        mag.set(power);
    }
    public double getVelocity(){return mag.getCorrectedVelocity();}
    public double getPosition(){return mag.getCurrentPosition();}
}
