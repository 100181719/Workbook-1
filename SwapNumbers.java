import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first integer: ");
        int x = input.nextInt();

        System.out.print("Enter second integer: ");
        int y = input.nextInt();

        System.out.println("Original: " + x + ", " + y);

        int temp = x;
        x = y;
        y = temp;

        System.out.println("Swapped: " + x + ", " + y);

        input.close();
    }
}

