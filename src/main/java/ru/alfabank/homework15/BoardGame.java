package ru.alfabank.homework15;

public class BoardGame {

    private String gameName;
    private int minPlayerAge;
    private int rentalCostForDay;
    private boolean isRented;

    public BoardGame(String gameName, int minPlayerAge, int rentalCostForDay) {
        if (gameName == null) {
            throw new IllegalArgumentException("Game name can't be null");
        }
        if (gameName.isEmpty()) {
            throw new IllegalArgumentException("Game name can't be empty");
        }
        if (minPlayerAge < 0) {
            throw new IllegalArgumentException("Player is to young");
        }
        if (rentalCostForDay <= 0) {
            throw new IllegalArgumentException("Price is too law");
        }
        this.gameName = gameName;
        this.minPlayerAge = minPlayerAge;
        this.rentalCostForDay = rentalCostForDay;
    }

    public String getGameName() {
        return gameName;
    }

    public int getMinPlayerAge() {
        return minPlayerAge;
    }

    public int getRentalCostForDay() {
        return rentalCostForDay;
    }

    public boolean isRented() {
        return isRented;
    }

    public boolean canBeRentedBy(int age) {
        return age >= minPlayerAge;
    }

    public void setRented(boolean rented) {
        this.isRented = rented;
    }
}
