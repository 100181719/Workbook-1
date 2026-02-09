import java.util.Scanner;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DaysOld {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter day: ");
        int day = input.nextInt();

        System.out.print("Enter month: ");
        int month = input.nextInt();

        System.out.print("Enter year: ");
        int year = input.nextInt();

        LocalDate dob = LocalDate.of(year, month, day);
        long days = ChronoUnit.DAYS.between(dob, LocalDate.now());

        System.out.println("You are " + days + " days old.");

        input.close();
    }
}
