package ru.alfabank.homework.homework15;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import ru.alfabank.homework.homework15.hooks.BaseTest;
import ru.alfabank.homework15.BoardGame;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RentalCostTest extends BaseTest {

    // метод с тестовыми данными
    static Stream<Arguments> provideRentalCostData() {
        return Stream.of(
                Arguments.of("Arkham Horror", 99, 1, 99),
                Arguments.of("Delta Green", 300, 3, 900),
                Arguments.of("D&D", 990, 10, 9900),
                Arguments.of("Pathfinder", 199, 7, 1393)
        );
    }

    @ParameterizedTest
    @MethodSource("provideRentalCostData")
    void shouldCalculateCost(String gameName, int costForDay,
                             int days, int expectedTotalCost) {

        BoardGame game = new BoardGame(gameName, 18, costForDay);
        rental.addGame(game);

        int actualCost = rental.calculateCost(gameName, days);

        assertEquals(expectedTotalCost, actualCost, "Cost should be calculated correctly");
    }

    @Test
    void shouldThrowExceptionWhenCalculatingCostForNonExistingGame() {

        assertThrows(IllegalArgumentException.class, () ->
                        rental.calculateCost("Pathfinder", 1),
                "Calculating cost for a non-existing game should throw an exception");
    }

    @ParameterizedTest
    @CsvSource
            ({
                    "0",
                    "-3"
            })
    void shouldThrowExceptionWhenRentalDaysAreNotPositive(int days) {
        BoardGame game = new BoardGame("Pathfinder", 18, 90);
        rental.addGame(game);

        assertThrows(IllegalArgumentException.class, () -> rental.calculateCost("Pathfinder", days),
                "Calculating for term <= 0 should throw an exception");

    }

}
