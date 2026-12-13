package homework.homework16.steps;

import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.И;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;

public class BookingSteps3 {

    @Дано("в ресторане {int} столов вместимостью {int} человек")
    public void вРесторанеСтоловВместимостьюЧеловек(int arg0, int arg1) {
        System.out.println("Start!");
    }

    @Дано("гость бронирует столик на {int} человек на {int}")
    public void гостьБронируетСтоликНаЧеловекНа(int seats, int time) {
        System.out.println(seats);
        System.out.println(time);
    }


    @Когда("есть доступные для бронирования столики в {int}")
    public void естьДоступныеДляБронированияСтоликиВВремя(int time) {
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
}
