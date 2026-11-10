package org.firstinspires.ftc.teamcode.Subsystems.Outtake;

import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Utils.HardwareRobot;


public class MagblockSubsystem {
    private final Servo magblock;

    public static double upPosition = 1;
    public static double downPosition = 0;

    public MagblockSubsystem(Servo Mags) {
        magblock = Mags;
    }
    public void up() {magblock.setPosition(upPosition);}
    public void down() {magblock.setPosition(downPosition);}

}
