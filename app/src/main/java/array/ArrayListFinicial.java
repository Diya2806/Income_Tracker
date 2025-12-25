package array;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class ArrayListFinicial {
    public static List<String> getFinancialYears() {
        List<String> years = new ArrayList<>();

        Calendar calendar = Calendar.getInstance();
        int currentMonth = calendar.get(Calendar.MONTH); // Jan = 0, ..., Dec = 11
        int currentYear = calendar.get(Calendar.YEAR);

        // Determine latest financial year start
        int latestFYStart = (currentMonth >= Calendar.APRIL) ? currentYear : currentYear - 1;

        int startYear = 2020; // Change this to your preferred starting year

        for (int year = startYear; year <= latestFYStart; year++) {
            years.add(year + "-" + (year + 1));
        }

        return years;
}
}
