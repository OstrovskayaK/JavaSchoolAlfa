package ru.alfabank.homework.homework15;

import org.junit.jupiter.api.Test;
import ru.alfabank.homework.homework15.Hooks.BaseTest;
import ru.alfabank.homework15.BoardGame;

import static org.junit.jupiter.api.Assertions.*;

public class GameRentalTest extends BaseTest {

    @Test
    public void shouldThrowExceptionForNotExistingGame() {
        String gameName = "Delta Green";
        int customerAge = 99;

        assertThrows(IllegalArgumentException.class,
                () -> rental.rentGame(gameName, customerAge),
                "Exeption - rent not existing game");
    }

    @Test
    void shouldNotRentToUnderage() {
        BoardGame game = new BoardGame("Delta Green", 18, 99);
        rental.addGame(game);

        boolean result = rental.rentGame("Delta Green", 5);
        assertFalse(result, "Too Young");
        assertFalse(game.isRented(), "");
    }

    @Test
    void shouldRentSuccessfully() {
        BoardGame game = new BoardGame("Delta Green", 18, 99);
        rental.addGame(game);

        boolean result = rental.rentGame("Delta Green", 25);

        assertTrue(result, "Rented successfully");
        assertTrue(game.isRented(), "Should have rented status");
    }

    @Test
    void shouldNotRentAlreadyRentedGame() {
        BoardGame game = new BoardGame("Delta Green", 18, 99);
        rental.addGame(game);
        rental.rentGame("Delta Green", 25);

        boolean result = rental.rentGame("Delta Green", 30);

        assertFalse(result, "Game is already rented");
        assertTrue(game.isRented(), "Game should remain rented");
    }
}
