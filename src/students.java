import java.util.Scanner;

public class students{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter marks for Subject 1: ");
        int mark1 = input.nextInt();

        System.out.print("Enter marks for Subject 2: ");
        int mark2 = input.nextInt();

        System.out.print("Enter marks for Subject 3: ");
        int mark3 = input.nextInt();

        double average = (mark1 + mark2 + mark3) / 3.0;
        System.out.println("Average Marks: " + average);

        char grade;
        if (average >= 90 && average <= 100) {
            grade = 'A';
        } else if (average >= 75) {
            grade = 'B';
        } else if (average >= 50) {
            grade = 'C';
        } else if (average >= 35) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        System.out.println("Grade: " + grade);

        input.close();
    }
}
