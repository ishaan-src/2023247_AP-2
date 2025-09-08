import java.util.*;

public class TeachingAssistant extends Student {

    public TeachingAssistant(){
        super();
    }
    public TeachingAssistant(String username, String contact, String password, String name) {
        super(username, contact, password, name); 
    }

    public void viewStudentDetails(Student student) {
        System.out.println("STUDENT DETAILS");
        System.out.println("Student Username: "+ student.getUsername());
        System.out.println("Student Name: "+ student.getName());
        System.out.println("Student Contact: "+ student.getContact());
        if(!student.getEnrolledCourses().isEmpty()){
            System.out.println("Enrolled Courses are: ");
            for(Course course: student.getEnrolledCourses()){
                System.out.print(course.getName()+", ");
            }
        }
        else
            System.out.println("Student has no enrolled Courses!!");
        
        if(!student.getCompletedCourses().isEmpty()){
            System.out.println("Completed Courses are: ");
            for(StudentGrades grade: student.getCompletedCourses()){
                System.out.println(grade.getCourse().getName()+" Grade: "+ grade.getGrade());
            }
        }
        else
            System.out.println("Student has not completed any Courses!!");
    }

    public void updateStudentDetails(Student student) {

        Scanner in = new Scanner(System.in);
        System.out.println("UPDATE STUDENT DETAILS");
        System.out.println("\n                What do you want to update  \n");
                    System.out.println("                1 Student Name");
                    System.out.println("                2 Student Contact");
                    System.out.println("                3 Update Student Grades for enrolled courses\n");
                    System.out.print("Choose (1/2/3): ");
        int i = in.nextInt();
        switch(i) {
            case 1:
                System.out.print("Enter new Student Name ");
                in.nextLine();
                String name = in.nextLine();
                student.setName(name);
                break;
            case 2:
                System.out.print("Enter new Student Contact ");
                in.nextLine();
                String contact = in.nextLine();
                student.setContact(contact);
                break;
            case 3:
                System.out.print("Please enter grades for student's enrolled courses\n");
                for(Course course : student.getEnrolledCourses()){
                    System.out.print("Enter Grade for Course name "+ course.getName()+ ": ");
                    in.nextLine();
                    int g = in.nextInt();
                    StudentGrades studentGrades = new StudentGrades(); // COMPOSITION RELATIONSHIP BETWEEN STUDENT AND STUDENTGRADE
                    studentGrades.setCourse(course);
                    studentGrades.setGrade(g);
                    studentGrades.setSemester(student.getSemester());
                    student.getCompletedCourses().add(studentGrades);
                    course.getStudents().remove(student);
                }
            

                student.setSemester(student.getSemester()+1);
                student.setEnrolledCourses(new ArrayList<>());
                System.out.print("Grades updated and entered in semester" + student.getSemester());
                break;

            default:
                System.out.println("Invalid input");
                break;
            
        }
    }
}
