package ru.alfabank.homework.homework16.steps;

import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.И;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;

public class BookingStepsBase {


    @Дано("в ресторане {int} столиков вместимостью {int} человек")
    public void вРесторанеСтоликовВместимостьюЧеловек(int arg0, int arg1) {
        System.out.println("All available tables");
    }

    @Дано("гость бронирует столик на {int} человека на {double}")
    public void гостьБронируетСтоликНаЧеловекаНа(int arg0, double arg2) {
        System.out.println("Booking table");

    }
//    успешная бронь

    @Когда("есть доступные для брони столики в {double}")
    public void естьДоступныеДляБрониСтоликиВ(double arg) {
        System.out.println("Has available tables");
    }

    @И("среди свободных столиков есть на {int} человека и более")
    public void средиСвободныхСтоликовЕстьНаЧеловекаИБолее(int arg0) {
        System.out.println("Has available tables");
    }

    @Тогда("столик забронирован")
    public void столик() {
        System.out.println("SUCCESS");
    }


//отказ брони

    @Когда("нет доступных для брони стиликов на {double}")
    public void нетДоступныхДляБрониСтиликовНа(double arg0) {
        System.out.println("No available tables");
    }

    @И("нет доступных столиковна {int} и более человек")
    public void нетДоступныхСтоликовнаИБолееЧеловек(int arg0) {
        System.out.println("No available tables");
    }

    @Тогда("столик не забронирован")
    public void столикНеЗабронирован() {
        System.out.println("FAIL");
    }


//отмена брони

    @Дано("гость ранее забронировал столик")
    public void гостьРанееЗабронировалСтолик() {
        System.out.println("Actual booking");
    }

    @Когда("гость отменяет бронь")
    public void гостьОтменяетБронь() {
        System.out.println("Cancel booking");
    }

    @Тогда("бронь отменена")
    public void броньОтменена() {
        System.out.println("Booking canceled");
    }

    @И("столик обозначен как свободный")
    public void столикОбозначенКакСвободныи() {
        System.out.println("Mark table as free");
    }

}
