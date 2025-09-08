import java.time.LocalDate;
import java.util.*;
class Complaint {

    private int id;
    private String description;
    private String status;
    private static int counter = 0;
    private LocalDate date;
    private String resolutionDetails= "";    
    // Constructor
    public Complaint(String description) {
        this.description = description;
        this.status = "Pending"; // Default status
        counter = counter+1;
        this.id = counter;
        date = LocalDate.now();
    }
    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
     public LocalDate getDate() {
        return this.date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getResolutionDetails() {
        return this.resolutionDetails;
    }

    public void setResolutionDetails(String resolutionDetails) {
        this.resolutionDetails = resolutionDetails;
    }
    
}



public class Admin extends User {

    public Admin(String username, String contact, String password, String name) {
        super(username, contact, password, name);
    }

    public void viewCourses(ArrayList<Course> all_courses) {

        // jo all course list mei h vo saari dikhani h
        System.out.println("Course List:");
        System.out.println("-----------------------------------------------------");
         System.out.printf("%-5s %-15s %-20s %-10s %-15s %-15s%n", "Code", "Name", "Professor", "Credits", "Prerequisite", "Time");
        System.out.println("-----------------------------------------------------");

        for (Course course : all_courses) {
            String prereqName = (course.getPrerequisite() != null) ? course.getPrerequisite().getName() : "None";
            System.out.printf("%-5d %-15s %-20s %-10d %-15s %-15s%n",
                course.getCode(), course.getName(), course.getProfessor().getName(), course.getCredits(), prereqName, course.getTime());
        }
        
        System.out.println("-----------------------------------------------------");
        
    }

    public void addCourse(ArrayList<Professor> professors, ArrayList<Course> courses){

        Scanner in = new Scanner(System.in);

        System.out.println("Enter Course Name: ");
        String courseName = in.nextLine();
        System.out.println("Enter Course Professor username: ");
        String profUsername = in.nextLine();

        Professor p1 = null;
        for (Professor prof: professors){
            if (prof.getUsername().equals(profUsername)){
                p1 = prof;
            }
        }

        if (p1 == null){
            System.out.println("Wrong username of Professor");
            return;
        }

        System.out.println("Enter Course credits: ");
        int cred = in.nextInt();

        Course pr = null;
        System.out.println("Do you want to set any prerequisite ?(y/n) ");
        in.nextLine();

        String b = in.nextLine();
        if (b.equals("y")){
            viewCourses(courses);
            System.out.println("Enter course code ");

            int c = in.nextInt();

            for (Course course: courses){
                if (course.getCode() == c){
                    pr = course;
                    break;
                }
            }

            if (pr == null) System.out.println("Wrong courseID of prerequisite");
            
        }
        


        System.out.println("Enter Course time in HH:MM - HH::MM format: ");
        String courseTime = in.nextLine();
        // in.nextLine();
        System.out.println("course time " + courseTime);


        System.out.println("Enter Course location: ");
        // in.nextLine();

        String courseLocation = in.nextLine();
        System.out.println("course loc " + courseLocation);
          //CHECK

        System.out.println("Enter Course syllabus: ");
        String courseSyll = in.nextLine();
        // in.nextLine();
        
        System.out.println("Enter Course enrollmentLimit: ");
        int enrollment_limit = in.nextInt();
        
        Course course = new Course(courseName,p1,cred,pr,courseTime,courseLocation,courseSyll,enrollment_limit);
    
        p1.getCourses().add(course);
        courses.add(course);
        System.out.println("Course Added Successfully!!");
    }


    
    public void deleteCourse(ArrayList<Student> students, ArrayList<Professor> professors, ArrayList<Course> courses, Course course){
        if(!course.getStudents().isEmpty()){
             System.out.println("Students are enrolled, course can't be deleted");
             return;
        }
        for(Student student : students){
            for(StudentGrades studentGrade : student.getCompletedCourses()){
                if(studentGrade.getCourse().getCode()== course.getCode()){
                    System.out.println("Students have grades alloted for this course in past, course can't be deleted");
                    return;
                }
            }
        }
        Professor professor = course.getProfessor();
        courses.remove(course);
        professor.getCourses().remove(course);
        System.out.println("course deleted!!");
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
        }else
            System.out.println("Student has no enrolled Courses!!");
        
        if(!student.getCompletedCourses().isEmpty()){
            System.out.println("Completed Courses are: ");
            for(StudentGrades grade: student.getCompletedCourses()){
                System.out.println(grade.getCourse().getName()+" Grade: "+ grade.getGrade());
            }
        }else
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
                System.out.print("Please enter grades for student's enrolled courses");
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
    public void assignProffesorToCourse(Course c1, Professor professor) {
       c1.setProfessor(professor);
       professor.getCourses().add(c1);
    }

    // Handle and update complaints from the universal list
    public void viewComplaints(ArrayList<Complaint> complaintList) {
        if (!complaintList.isEmpty()){
            System.out.println("List of Complaints");
        for(Complaint complaint : complaintList){
            System.out.println("\n\nComplaint Id: "+ complaint.getId());
            System.out.println("Complaint Description: "+ complaint.getDescription());
            System.out.println("Complaint Status: "+ complaint.getStatus());
            if(!complaint.getResolutionDetails().equals(""))
                System.out.println("Resolution Details: "+ complaint.getResolutionDetails());
            
        }
        }
        else System.out.println("No complaints found");
    }
    public void updateComplaintStatus(Complaint complaint) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter new status for complaint Id "+ complaint.getId()+": ");
        String status = in.nextLine();
        
        if(status.equals("resolved")){
            complaint.setStatus(status);
            System.out.print("Enter Resolution Details: ");
            complaint.setResolutionDetails(in.nextLine());
        }
        else System.out.print("Wrong status(can only enter 'resolved' ) ");

    }

    public void filterComplaintsByStatus(String status, ArrayList<Complaint> complaintList){
        ArrayList<Complaint> arr = new ArrayList<>();
        for(Complaint complaint : complaintList){
            if(complaint.getStatus().equals(status)){
                arr.add(complaint);
            }
        }
        if (!arr.isEmpty()) viewComplaints(arr);
        else System.out.print("No complaints found with such status");
        
    }

    public void filterComplaintsByDate(ArrayList<Complaint> complaintList){
        Scanner in = new Scanner(System.in);
        ArrayList<Complaint> arr = new ArrayList<>();
        System.out.print("Enter date in format format (YYYY-MM-DD): ");
        LocalDate localDate;
        try {
            localDate = LocalDate.parse(in.nextLine());
        } catch (Exception e) {
            System.out.println("Error: Unable to parse date ");
            return;
        }
        for(Complaint complaint : complaintList){
            if(complaint.getDate().equals(localDate)){
                arr.add(complaint);
            }
        }
        if (!arr.isEmpty()) viewComplaints(arr);
        else System.out.print("No complaints found with such date");
        
    }
}
