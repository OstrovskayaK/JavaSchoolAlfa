package ru.alfabank.homework14;

public class Cinema {

    //два поля
    public String cinemaName;
    private int numberOfHalls;

    // два конструктора
    public Cinema(String cinemaName, int numberOfHalls) {
        this.cinemaName = cinemaName;
        this.numberOfHalls = numberOfHalls;
    }

    protected Cinema() {
    }

    // два метода
    public String getCinemaName() {
        return cinemaName;
    }

    int showCinemaHallNumber() {
        return numberOfHalls;
    }
}
