package ru.alfabank.homework.homework15;

import org.junit.jupiter.api.Test;
import ru.alfabank.homework.homework15.Hooks.BaseTest;
import ru.alfabank.homework15.BoardGame;
import ru.alfabank.homework15.GameRental;

import static org.junit.jupiter.api.Assertions.*;

public class GameCatalogTest extends BaseTest {

    @Test
    void shouldThrowExceptionForAddingNull() {


        assertThrows(IllegalArgumentException.class, () -> rental.addGame(null), "Exception When adding null");
    }

    @Test
    void shouldFindGame() {

        BoardGame game = new BoardGame("Delta Green", 18, 99);

        rental.addGame(game);
        BoardGame result = rental.findGame("Delta Green");

        assertSame(game, result, "Incorrect game");
    }

    @Test
    void shouldThrowExceptionForDuplicate() {

        BoardGame game1 = new BoardGame("Delta Green", 18, 99);
        BoardGame game2 = new BoardGame("Delta Green", 6, 666);

        rental.addGame(game1);

        assertThrows(IllegalArgumentException.class,() -> rental.addGame(game2), "Exception When adding duplicate");
    }

    @Test
    void shouldReturnNotExistingGame() {

        BoardGame game1 = new BoardGame("Delta Green", 18, 99);
        rental.addGame(game1);

        BoardGame result = rental.findGame("Pathfinder");

        assertNull(result, "Game do not Exists");
    }
}
