import java.util.Scanner;

public class SavingsInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter deposit amount: ");
        double deposit = input.nextDouble();

        double total = deposit + (deposit * 0.01);

        System.out.println("Amount after 1 year: " + total);

        input.close();
    }
}
