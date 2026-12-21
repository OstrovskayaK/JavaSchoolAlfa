package ru.alfabank.homework.homework17.steps;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

public class Hooks {
    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://serverest.dev";
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
}
