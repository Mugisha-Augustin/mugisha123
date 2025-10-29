import java.util.Scanner;

public class sum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask the user to enter three angles
        System.out.print("Enter first angle: ");
        int angle1 = input.nextInt();

        System.out.print("Enter second angle: ");
        int angle2 = input.nextInt();

        System.out.print("Enter third angle: ");
        int angle3 = input.nextInt();

        // Check if the sum of angles is 180 and all angles are positive
        if (angle1 > 0 && angle2 > 0 && angle3 > 0 && (angle1 + angle2 + angle3 == 180)) {
            System.out.println("The triangle is valid.");
        } else {
            System.out.println("The triangle is NOT valid.");
        }

        input.close();
    }
}
