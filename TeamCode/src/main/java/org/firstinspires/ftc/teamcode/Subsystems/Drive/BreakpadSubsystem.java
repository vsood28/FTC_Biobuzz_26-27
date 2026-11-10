
package org.firstinspires.ftc.teamcode.Subsystems.Drive;

import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Utils.HardwareRobot;

public class BreakpadSubsystem {
    public static double upPosition = 1;
    public static double downPosition = 0;

    public Servo breakPad;

    public BreakpadSubsystem(Servo servo1) {

        breakPad = servo1;
    }
    public void up() {breakPad.setPosition(upPosition);}
    public void down() {breakPad.setPosition(downPosition);}

}
