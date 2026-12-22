package ru.alfabank.homework.homework15.Hooks;

import org.junit.jupiter.api.BeforeEach;
import ru.alfabank.homework15.GameRental;

public class BaseTest {

    protected GameRental rental;

    @BeforeEach
    void setUp() {
        rental = new GameRental();
    }
}
