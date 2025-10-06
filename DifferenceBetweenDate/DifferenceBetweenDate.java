import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;

public class DifferenceBetweenDate {

    public static Duration durationBetweenTime(LocalTime localTime1, LocalTime localTime2) {
        // your code here
        if (localTime1 == null || localTime2 == null ) {
            return null;
        }
        Duration x = Duration.between(localTime1, localTime2);
        if (x.isNegative()) {
            x = x.negated();
        }
        return x;
    }

    public static Period periodBetweenDate(LocalDate date1, LocalDate date2) {
        // your code here
        if (date1 == null || date2 == null ) {
            return null;
        }
        if (date2.isBefore(date1)) {
            return Period.between(date2, date1);
        }
        return Period.between(date1, date2);
    }

    public static Long numberOfHoursBetweenDateTime(LocalDateTime dateTime1, LocalDateTime dateTime2) {
        // your code here
        if (dateTime1 == null || dateTime2 == null ) {
            return null;
        }
        Long x = Duration.between(dateTime1, dateTime2).toHours();
        if (x < 0) {
            return -Duration.between(dateTime1, dateTime2).toHours();
        }
        return Duration.between(dateTime1, dateTime2).toHours();
    }
    public static void main(String[] args) {
        Duration duration = DifferenceBetweenDate.durationBetweenTime(LocalTime.of(12, 54, 32), LocalTime.of(21, 23, 53));
        System.out.println(duration.toHoursPart() + "H" + duration.toMinutesPart() + "M" + duration.toSecondsPart() + "S");
        Period period = DifferenceBetweenDate.periodBetweenDate(LocalDate.of(2020, 10, 13), LocalDate.of(2022, 5, 8));
        System.out.println(period.getYears() + "Y" + period.getMonths() + "M" + period.getDays() + "D");


        System.out.println(DifferenceBetweenDate.numberOfHoursBetweenDateTime(LocalDateTime.of(2022, 4, 12, 16, 18, 56), LocalDateTime.of(2022, 5, 10, 21, 54, 56)));
    }
}