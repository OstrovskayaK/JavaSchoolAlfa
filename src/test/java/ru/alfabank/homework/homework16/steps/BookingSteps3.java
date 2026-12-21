package ru.alfabank.homework.homework16.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.И;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;

import java.util.List;
import java.util.Map;

public class BookingSteps3 {

    // Задание 3

    @Дано("в ресторане {int} столов вместимостью {int} человек")
    public void вРесторанеСтоловВместимостьюЧеловек(int arg0, int arg1) {
        System.out.println("Start!");
    }

    @Дано("гость бронирует столик на {int} человек на {word}")
    public void гостьБронируетСтоликНаЧеловекНа(int seats, String time) {
        System.out.println(seats);
        System.out.println(time);
    }


    @Когда("есть доступные для бронирования столики в {word}")
    public void естьДоступныеДляБронированияСтоликиВВремя(String time) {
        System.out.println("Time check" + time);
    }

    @И("среди свободных столиков есть на {int} человек и более")
    public void средиСвободныхСтоликовЕстьНаЧислоЧеловекИБолее(int seats) {
        System.out.println("Quantity check" + seats);
    }


    @Тогда("стол {word}")
    public void столСтатус(String status) {
        System.out.println(status);
    }


    //Задание 4
    @Дано("в ресторане доступны столы")
    public void hasAvailableTables(DataTable dataTable) {

        List<Map<String, String>> tables = dataTable.asMaps();
        System.out.println(tables);
    }

    @И("оставляет комментарий")
    public void оставляетКомментарии(String comment) {
        System.out.println(comment);
    }
}
