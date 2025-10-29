import java.util.Scanner;

public class subject{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        double number = input.nextDouble();
        double absoluteValue = Math.abs(number);

        System.out.println("The absolute value of " + number + " is " + absoluteValue);

        input.close();
    }
}