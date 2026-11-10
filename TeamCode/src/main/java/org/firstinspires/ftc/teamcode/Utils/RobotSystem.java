package org.firstinspires.ftc.teamcode.Utils;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Subsystems.CV.CVLower;
import org.firstinspires.ftc.teamcode.Subsystems.CV.CVSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.CV.CVUpper;
import org.firstinspires.ftc.teamcode.Subsystems.CV.ColorSense;
import org.firstinspires.ftc.teamcode.Subsystems.Drive.DriveSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Intake.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Intake.MagSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Outtake.ShooterSubsystem;


public class RobotSystem {
    public HardwareRobot hardwareRobot;
    public DriveSubsystem drive;
    public ShooterSubsystem shooter;
    public MagSubsystem mag;
    public IntakeSubsystem intake;
    public CVSubsystem cv;
    public ColorSense colorSense;
    public RobotSystem(HardwareMap hardwareMap, LinearOpMode opMode) {
        this.hardwareRobot = new HardwareRobot(hardwareMap);
        this.mag = new MagSubsystem(hardwareRobot.magazine);
        this.intake = new IntakeSubsystem(hardwareRobot.intake);
        this.colorSense = new ColorSense(hardwareRobot.cs);
        this.drive = new DriveSubsystem(hardwareRobot.leftFront, hardwareRobot.rightFront, hardwareRobot.leftBack, hardwareRobot.rightBack);
//        this.shooter = new ShooterSubsystem(hardwareRobot.shooter);
        this.cv = new CVSubsystem(new CVLower(hardwareRobot.limelightLower), new CVUpper(hardwareRobot.limelightUpper));
    }
}
