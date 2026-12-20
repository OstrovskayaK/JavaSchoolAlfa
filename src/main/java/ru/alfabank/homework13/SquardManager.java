package ru.alfabank.homework13;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;


public class SquardManager {


    public void demonstrateListCreations() {

        ArrayList<String> mainSquard = new ArrayList<>();
        mainSquard.add("Soldier1");
        mainSquard.add("Soldier2");
        mainSquard.add("Soldier3");
        mainSquard.add("Soldier4");

        List<String> supportSquard = Arrays.asList(
                "Support1",
                "Support2",
                "Support3"
        );

        List<String> eliteSquard = List.of(
                "EliteSoldier1",
                "EliteSoldier2"
        );
        try {
            mainSquard.add("Soldier5");
            System.out.println("Soldied added");
        } catch (UnsupportedOperationException ignored) {
            System.out.println(ignored.getClass().getSimpleName());
        }

        try {
            mainSquard.remove(1);
            System.out.println("Soldier removed");
        } catch (UnsupportedOperationException ignored) {
            System.out.println(ignored.getClass().getSimpleName());
        }

        try {
            supportSquard.add("Support3");
            System.out.println("Support added");
        } catch (UnsupportedOperationException ignored) {
            System.out.println(ignored.getClass().getSimpleName());
        }

        try {
            supportSquard.remove(1);
            System.out.println("Support removed");
        } catch (UnsupportedOperationException ignored) {
            System.out.println(ignored.getClass().getSimpleName());
        }

        try {
            eliteSquard.add("Elite3");
            System.out.println("Support added");
        } catch (UnsupportedOperationException ignored) {
            System.out.println(ignored.getClass().getSimpleName());
        }

        try {
            eliteSquard.remove(1);
            System.out.println("Support removed");
        } catch (UnsupportedOperationException ignored) {
            System.out.println(ignored.getClass().getSimpleName());
        }

    }

    public void filterOutCowards(List<String> squad) {
        for (String cowards : squad) {
            System.out.println(cowards);
        }
        Iterator<String> iterator = squad.iterator();
        while (iterator.hasNext()) {
            String soldier = iterator.next();

            if (soldier.contains("coward")) {
                iterator.remove();
            }
        }
        for (String cowards : squad) {
            System.out.println(cowards);
        }

    }

    public static void main(String[] args) {

        // часть 2 - проверка добавления\удаления в отряды
        SquardManager manager1 = new SquardManager();
        manager1.demonstrateListCreations();

        // часть 3 проверка трусов
        ArrayList<String> cowards = new ArrayList<>();
        cowards.add("Vasya1");
        cowards.add("coward Vasya 4");
        cowards.add("Vasya2");
        cowards.add("coward Vasya 5");
        cowards.add("Vasya3");

        manager1.filterOutCowards(cowards);
    }
}
