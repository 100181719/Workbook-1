import java.util.Scanner;
import java.time.Year;

public class YearOfBirth {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your age please:");
        int age = input.nextInt();

        int birthyear = Year.now().getValue() - age;

        System.out.println("You were born in " + birthyear);
        input.close();

    }
    
}
