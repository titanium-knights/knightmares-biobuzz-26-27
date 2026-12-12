package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class BallSorter {
//    private final double CENTER = 0.475;
    private final double CENTER = 0.63;
    private final double NECTAR = 0.32;
    private final double POLLEN = 0.675;
    private final Servo sorter;

    public BallSorter(HardwareMap hmap) {
        this.sorter = hmap.get(Servo.class, "sort");
    }

    public void sort(BallDeterminer.BallType ballType) {
//        switch (ballType) {
//            case Nectar:
//                sorter.setPosition(NECTAR);
//                break;
//            case Pollen:
//                sorter.setPosition(POLLEN);
//                break;
//            default:
//                sorter.setPosition(CENTER);
//                break;
//        }
        sorter.setPosition(0.6);
    }

    public void pushPollen() {
        sorter.setPosition(0);
    }
    public void stopPollen() {
        sorter.setPosition(CENTER);
    }
    public void routePollen() {
        sorter.setPosition(POLLEN);
    }
}
