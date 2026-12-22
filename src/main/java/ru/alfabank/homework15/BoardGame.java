package ru.alfabank.homework15;

public class BoardGame {
    public BoardGame() {
    }

    String gameName;
    int minPlayerAge;
    double rentalCostForDay;
    boolean isRented;

    public BoardGame(String gameName) {
        if (gameName == null) {
            throw new IllegalArgumentException("Game name can't be null");

        }
    }
}
