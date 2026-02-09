import java.util.Scanner;

public class RectangleCalc {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter length: ");
        double length = input.nextDouble();

        System.out.print("Enter height: ");
        double height = input.nextDouble();

        double area = length * height;
        double perimeter = 2 * (length + height);

        System.out.println("Area: " + area);
        System.out.println("Perimeter: " + perimeter);

        input.close();
    }
}

