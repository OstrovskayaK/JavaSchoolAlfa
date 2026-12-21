package ru.alfabank.homework.homework16.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
    @Before
    public void scenarioStart(Scenario scenario) {
        System.out.println("СТАРТ!  Допустим, " + scenario.getName());
    }

    @After
    public void scenarioFinish(Scenario scenario) {
        System.out.println("ФИНАЛ!  Допустим, " + scenario.getStatus());
    }
}
