package org.firstinspires.ftc.teamcode.Subsystems.Outtake;

import com.qualcomm.robotcore.hardware.Servo;

public class PTO {
    private final Servo PtoS;

    public double UP = 1;
    public double DOWN = 0.78;

    public PTO(Servo p1) {
        this.PtoS = p1;
    }

    public void PTOup(){
        this.PtoS.setPosition(UP);
    }

    public void PTOdown(){
        this.PtoS.setPosition(DOWN);
    }

}
