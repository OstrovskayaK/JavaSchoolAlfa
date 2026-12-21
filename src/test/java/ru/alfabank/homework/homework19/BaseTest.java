package ru.alfabank.homework.homework19;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.BeforeAll;

public class BaseTest {

    @BeforeAll
    static void setup() {
        Configuration.browser = "chrome";
//        Configuration.headless = false;
//        Configuration.pageLoadStrategy = "none";
        Configuration.baseUrl = "https://the-internet.herokuapp.com/";
        Configuration.timeout = 50000;

        Selenide.open("/");
    }

}
