import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.Locale;

public class ParseDate {

    public static LocalDateTime parseIsoFormat(String stringDate) {
        // your code here
        if (stringDate == null || stringDate.isEmpty()) {
            return null;
        }
        LocalDateTime time = LocalDateTime.parse(stringDate);
        return time;
    }

    public static LocalDate parseFullTextFormat(String stringDate) {
         if (stringDate == null || stringDate.isEmpty()) {
            return null;
        }
        DateTimeFormatter formatter = new DateTimeFormatterBuilder()
            .parseCaseInsensitive()  // this makes parsing ignore case
            .appendPattern("EEEE dd MMMM yyyy")
            .toFormatter(Locale.ENGLISH);

        return LocalDate.parse(stringDate, formatter);
    }

    public static LocalTime parseTimeFormat(String stringDate) {
        //null if eùmpty
        if (stringDate == null || stringDate.isEmpty()) {
            return null;
        }
        // your code here
        String[] parsedHours = stringDate.replaceAll(",", "").split(" ");
        int hours = Integer.parseInt(parsedHours[0]);
        String state = parsedHours[4];
        int minutes = Integer.parseInt(parsedHours[5]);
        int seconds = Integer.parseInt(parsedHours[8]);
        StringBuilder sb = new StringBuilder();
        sb.append(hours).append(":")
        .append(minutes).append(":")
        .append(seconds);
        if (state.equals("evening") && hours < 12) {
            hours += 12;
        } else if (state.equals("morning") && hours == 12) {
            hours = 0;
        }
        // System.out.println(Arrays.toString(parsedHours)); 
        // System.out.println(sb); 
        LocalTime time = LocalTime.of(hours, minutes, seconds);
        return time;
    }
    public static void main(String[] args) {
        System.out.println(ParseDate.parseIsoFormat("2022-04-25T20:51:28.709039322"));
        System.out.println(ParseDate.parseFullTextFormat("monday 25 april 2022"));
        System.out.println(ParseDate.parseTimeFormat("09 hours in the morning, 07 minutes and 23 seconds"));
    }
}