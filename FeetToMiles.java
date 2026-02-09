import java.util.Scanner;

public class FeetToMiles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter feet: ");
        double feet = input.nextDouble();

        System.out.println("Miles: " + (feet / 5280));

        input.close();
    }
}
