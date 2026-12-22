package ru.alfabank.homework.homework15;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ru.alfabank.homework15.BoardGame;

import static org.junit.jupiter.api.Assertions.*;

public class BoardGameTest {

    String gameName;
    int minPlayerAge;
    double rentalCostForDay;
    boolean isRented;


    //
    @Test
    void shouldThrowExceptionForNullName() {
        String gameName = null;
        int minPlayerAge = 30;
        double rentalCostForDay = 50;

        assertThrows(IllegalArgumentException.class, () ->
                        new ru.alfabank.homework15.BoardGame(gameName, minPlayerAge, rentalCostForDay),
                "Expected Exception for null value");
    }

    @Test
    void shouldThrowExceptionForEmptyName() {
        String gameName = "";
        int minPlayerAge = 30;
        double rentalCostForDay = 50;

        assertThrows(IllegalArgumentException.class, () ->
                        new ru.alfabank.homework15.BoardGame(gameName, minPlayerAge, rentalCostForDay),
                "Expected Exception for empty value");
    }

    @Test
    void shouldThrowExceptionForWrongAge() {
        String gameName = "Delta Green";
        int minPlayerAge = -60;
        double rentalCostForDay = 50;

        assertThrows(IllegalArgumentException.class, () ->
                        new ru.alfabank.homework15.BoardGame(gameName, minPlayerAge, rentalCostForDay),
                "Expected Exception for wrong age");
    }
    @Test
    void shouldThrowExceptionForZeroCost() {
        String gameName = "Delta Green";
        int minPlayerAge = 20;
        double rentalCostForDay = 0;

        assertThrows(IllegalArgumentException.class, () ->
                        new ru.alfabank.homework15.BoardGame(gameName, minPlayerAge, rentalCostForDay),
                "Expected Exception for wrong cost");
    }
    @Test
    void shouldThrowExceptionForBelowZeroCost() {
        String gameName = "Delta Green";
        int minPlayerAge = 20;
        double rentalCostForDay = -5;

        assertThrows(IllegalArgumentException.class, () ->
                        new ru.alfabank.homework15.BoardGame(gameName, minPlayerAge, rentalCostForDay),
                "Expected Exception for wrong cost");
    }

    @Test
    public void createBoardGame () {
        String gameName = "Delta Green";
        int minPlayerAge = 18;
        double rentalCostForDay = 99;

        BoardGame game = new BoardGame(gameName, minPlayerAge, rentalCostForDay);

        assertEquals(gameName, game.getGameName(), "Incorrect name");
        assertEquals(minPlayerAge, game.getMinPlayerAge(), "incorrect age");
        assertEquals(rentalCostForDay, game.getRentalCostForDay(), "Incorrect cost");
        assertFalse(game.isRented(), "Can't rent");

    }
// проверка возраста

    @ParameterizedTest
    @CsvSource
            ({
                    "17, false",
                    "18, true",
                    "99, true"
            })
void checkPlayerAge(int age, boolean expectedResult){

        BoardGame game = new BoardGame("Delta Green", 18, 99);

        boolean result = game.canBeRentedBy(age);

        assertEquals(expectedResult, result, "Adult control!");
    }
}
