import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.TextStyle;
import java.util.Locale;

public class FormatDate {

    public static String formatToFullText(LocalDateTime dateTime) {
        // your code here
        if (dateTime == null) {
            return null;
        }
        int day = dateTime.getDayOfMonth();
        String month = dateTime.getMonth().getDisplayName(TextStyle.FULL, Locale.FRENCH).substring(0,3).toLowerCase(); 
        int year = dateTime.getYear();
        int hours = dateTime.getHour();
        int minutes = dateTime.getMinute();
        int sec = dateTime.getSecond();

        return String.format("Le %d %s. de l'an %d à %dh%dm et %ds", day , month ,  year , hours, minutes, sec);
    }

    public static String formatSimple(LocalDate date) {
        // your code here
        if (date == null) {
            return null;
        }
        String month = date.getMonth().getDisplayName(TextStyle.FULL, Locale.ITALIAN).toLowerCase();
        int day = date.getDayOfMonth();
        int yy = date.getYear();
        String yystr = Integer.toString(yy);
        String YearStr = yystr.substring(yystr.length() - 2);
        return String.format("%s %d %s", month , day , YearStr );
    }

    public static String formatIso(LocalTime time) {
        // your code here
        if (time == null) {
            return null;
        }

        int hours = time.getHour();
        int minutes = time.getMinute();
        int sec = time.getSecond();
        int mil = time.getNano();
        if (mil <= 0) {
            return String.format("%d:%d:%d", hours, minutes, sec );
        }
        return String.format("%d:%d:%d.%d", hours, minutes, sec , mil);
    }

    public static void main(String[] args) {
        System.out.println(FormatDate.formatToFullText(LocalDateTime.of(2021, 11, 22, 13, 25, 46)));
        System.out.println(FormatDate.formatSimple(LocalDate.of(2022, 2, 13)));
        System.out.println(FormatDate.formatIso(LocalTime.of(16, 18, 56, 8495847)));
    }
}