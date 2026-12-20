package ru.alfabank.homework13;

import java.util.ArrayList;
import java.util.List;

public class MissionReport {

    String missionName;
    List<Alien> capturedAliens;
    int squadSize;

    @Override
    public String toString() {
        return "MissionReport" + "\n" +
                "Mission Name = '" + missionName + '\'' + "\n" +
                "Captured Aliens = " + capturedAliens.size() + "\n" +
                "Squad Size = " + squadSize;
    }

    public MissionReport(String missionName, List<Alien> capturedAliens, int squadSize) {
        this.missionName = missionName;
        this.capturedAliens = capturedAliens;
        this.squadSize = squadSize;
    }

    public static void main(String[] args) {

        List<Alien> capturedAliens = new ArrayList<>();
        capturedAliens.add(new Alien("Yjjgjhg", "HD 10180 g", 7));
        capturedAliens.add(new Alien("StarLord", "Ego", 1));
        capturedAliens.add(new Alien("Adora", "Xander", 9));

        MissionReport mission1 = new MissionReport("Area 51", capturedAliens, 50);
        System.out.println(mission1);

        MissionReport mission2 = new MissionReport("Area 51", capturedAliens, 50);

        // сравниваем отряды
        boolean m = mission1.equals(mission2);
        System.out.println("Reports are equal = " + m);

        boolean n = mission1 == mission2;
        System.out.println("Reports are equal = " + n);
    }
}
