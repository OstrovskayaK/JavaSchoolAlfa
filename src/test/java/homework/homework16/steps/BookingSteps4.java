package homework.homework16.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.ru.Дано;

import java.util.List;
import java.util.Map;

public class BookingSteps4 {
    @Дано("в ресторане доступны столы")
    public void hasAvailableTables(DataTable dataTable) {

        List<Map<String, String>> tables = dataTable.asMaps();
        System.out.println(tables);
    }
}
