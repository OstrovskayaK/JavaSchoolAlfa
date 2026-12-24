package ru.alfabank.homework.homework15;

import org.junit.jupiter.api.Test;
import ru.alfabank.homework.homework15.hooks.BaseTest;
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

        assertTrue(result, "should Rented successfully");
        assertTrue(game.isRented(), "Should have rented status");
    }

    @Test
    void shouldNotRentAlreadyRentedGame() {
        BoardGame game = new BoardGame("Delta Green", 18, 99);
        rental.addGame(game);
        rental.rentGame("Delta Green", 25);

        boolean result = rental.rentGame("Delta Green", 30);

        assertFalse(result, "Game is already rented");
        assertTrue(game.isRented(), "Game is still rented");
    }

    @Test
    void shouldNotReturnNonExistingGame() {
        boolean result = rental.returnGame("Pathfinder");

        assertFalse(result, "Returning a non-existing game should fail");
    }

    @Test
    void shouldNotReturnGameThatIsNotRented() {
        BoardGame game = new BoardGame("Delta Green", 18, 99);
        rental.addGame(game);

        boolean result = rental.returnGame(game.getGameName());

        assertFalse(result, "Returning not rented game should fail");
        assertFalse(game.isRented(), "Game should remain available");
    }

    @Test
    void shouldReturnGameSuccessfully() {
        BoardGame game = new BoardGame("Delta Green", 18, 99);
        rental.addGame(game);
        rental.rentGame("Delta Green", 25);

        boolean result = rental.returnGame(game.getGameName());

        assertTrue(result, "game should be returned successfully");
        assertFalse(game.isRented(), "Game should be available");
    }

    @Test
    void shouldResetCatalog() {
        BoardGame game1 = new BoardGame("Delta Green", 18, 99);
        BoardGame game2 = new BoardGame("D&D", 6, 990);
        BoardGame game3 = new BoardGame("Pathfinder", 12, 199);

        rental.addGame(game1);
        rental.addGame(game2);
        rental.addGame(game3);

        rental.rentGame("Delta Green", 90);
        rental.rentGame("D&D", 50);

        rental.reset();

        assertAll(
                () -> assertFalse(game1.isRented(), "Delta Green should be available after reset"),
                () -> assertFalse(game2.isRented(), "D&D should be available after reset"),
                () -> assertFalse(game3.isRented(), "Pathfinder should be available after reset")
        );
    }
}
