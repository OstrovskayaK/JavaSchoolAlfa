package ru.alfabank.homework15;

import java.util.ArrayList;
import java.util.List;

public class GameRental {

    private final List<BoardGame> catalog = new ArrayList<>();

    public void addGame(BoardGame game) {
        if (game == null) {
            throw new IllegalArgumentException("Game name can't be null");

        }

        String name = game.getGameName();
        BoardGame existingGame = findGame(name);
        if (existingGame != null) {
            throw new IllegalArgumentException("Game already exists");
        }

        catalog.add(game);
    }

    public BoardGame findGame(String gameName) {

        for (BoardGame game : catalog) {
            System.out.println(game.getGameName());

            if (game.getGameName().equals(gameName))
                return game;
        }
        return null;
    }

    public boolean rentGame(String gameName, int customerAge) {

        BoardGame existingGame = findGame(gameName);

        if (existingGame == null) {
            throw new IllegalArgumentException("Game do not exist");
        }
        if (existingGame.isRented()) {
            return false;
        }

        if (!existingGame.canBeRentedBy(customerAge)) {
            return false;
        }

        existingGame.setRented(true);

        return true;
    }
}
