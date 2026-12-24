package ru.alfabank.homework.homework15.hooks;

import org.junit.jupiter.api.BeforeEach;
import ru.alfabank.homework15.GameRental;

public abstract class BaseTest {

    protected GameRental rental;

    @BeforeEach
    void setUp() {
        rental = new GameRental();
    }
}
