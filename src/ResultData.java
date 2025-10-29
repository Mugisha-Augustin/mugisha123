
import java.util.Scanner;
class SchoolData {
    private String courseName;
    private String teacherName;
    public void courseData(String courseName) {
        this.courseName = courseName;
    }


    public void teacherData(String teacherName) {
        this.teacherName = teacherName;
    }

    public void displayInfo() {
        System.out.println(teacherName + " teaches " + courseName + " course.");
    }
}

public class ResultData {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SchoolData school = new SchoolData();

        System.out.print("ENTER YOUR NAME: ");
        String teacher = sc.nextLine();
        System.out.print("ENTER THE COURSE YOU TEACH: ");
        String course = sc.nextLine();

        school.teacherData(teacher);
        school.courseData(course);

        school.displayInfo();
    }
}

