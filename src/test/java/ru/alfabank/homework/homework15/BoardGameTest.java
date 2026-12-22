package ru.alfabank.homework.homework15;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class BoardGameTest {

    String gameName;
    int minPlayerAge;
    double rentalCostForDay;
    boolean isRented;

    @Test
    void shoudThrowExeptionForNullName() {
        String gameName = null;

        assertThrows(IllegalArgumentException.class, () -> new ru.alfabank.homework15.BoardGame(gameName), "Expected Exeptoin for null value");
    }
}
