package org.firstinspires.ftc.teamcode.Subsystems.CV;

import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Utils.HardwareRobot;

public class ColorSense {
    public ColorSensor cs;
    public ColorSense(ColorSensor cs) {
        this.cs = cs;
        cs.enableLed(true);
    }
    public int getAlpha() {return cs.alpha();}
    public int getGreen() {return cs.green();}
    public int getBlu() {return cs.blue();}
    public int getRed() {return cs.red();}
}
