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
}
