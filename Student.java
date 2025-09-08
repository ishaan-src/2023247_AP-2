import java.util.*;

class CourseFullException extends Exception {
    public CourseFullException(String message) {
        super(message);
    }
}

class DropDeadlinePassedException extends Exception{
    public DropDeadlinePassedException(String message){
        super(message);
    }
}

class StudentGrades{
    private Course course;
    private int grade;
    private int semester;

    public Course getCourse() {
        return this.course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public int getGrade() {
        return this.grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public int getSemester() {
        return this.semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

}

public class Student extends User {

    private ArrayList<Course> enrolledCourses = new ArrayList<>();
    private ArrayList<StudentGrades> completedCourses = new ArrayList<>();
    private int semester = 1;
    private ArrayList<Integer> complaintIds = new ArrayList<>();

    public Student(){
        super();
    }
    // Constructor for Student
    public Student(String username, String contact, String password, String name) {
        super(username, contact, password, name);  // Call User constructor
    }

    public int getSemester() {
        return this.semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public ArrayList<Integer> getComplaintIds() {
        return this.complaintIds;
    }

    public void setComplaintIds(ArrayList<Integer> complaintIds) {
        this.complaintIds = complaintIds;
    }


    public ArrayList<Course> getEnrolledCourses() {
        return this.enrolledCourses;
    }

    public void setEnrolledCourses (ArrayList<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }

    public ArrayList<StudentGrades> getCompletedCourses() {
        return this.completedCourses;
    }

    public void setCompletedCourses(ArrayList<StudentGrades> completedCourses) {
        this.completedCourses = completedCourses;
    }

    
    // 1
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
    

    //2
    public void registerCourse(Course c1) throws CourseFullException {

        if (c1.getStudents().size() + 1 > c1.getEnrollmentLimit()) {
            throw new CourseFullException("This course " + c1.getName() + " has reached its enrollment limit.");
        }
        int cred = 0;
        for (Course course : enrolledCourses) 
            cred+= course.getCredits();

        if(enrolledCourses.contains(c1)){
            System.out.println("This course " + c1.getName() + " is already enrolled");
            return;
        }
            
        else if(cred + c1.getCredits() >20){
            System.out.println(" Credit Limit Exceeded");
            return;
        }
        
        Course prerequisite = c1.getPrerequisite();
        boolean isPreDone = false;
        
        for (StudentGrades studentGrade : completedCourses) {
            Course course = studentGrade.getCourse(); 
            if (course.getCode() == c1.getCode()) {
                System.out.println("This course " + c1.getName() + " is already completed");
                return;
            }
            if(prerequisite != null && course.getCode() == prerequisite.getCode())
                isPreDone = true;
        }

        if(prerequisite != null  && !isPreDone){
            System.out.println("This course's prerequisite is not completed");
            return;
        }
            
    
        enrolledCourses.add(c1);
        c1.getStudents().add(this);
        System.out.println("The course " + c1.getName() + " is successfully enrolled");
    }

    //3
    public void viewSchedule() {

        if (enrolledCourses.isEmpty()){
            System.out.println("NO enrolled courses");
            return;
        }
        System.out.println("Week Schedule for all enrolled courses");
        for(Course course: enrolledCourses){
            System.out.println("\nCouse Name:\t"+ course.getName());
            System.out.println("Professor Name:\t"+ course.getProfessor().getName());
            System.out.println("Class Timing:\t"+ course.getTime());
            System.out.println("Class Location:\t"+ course.getLocation());
            System.out.println("---------------------");
        }
    }

    //4
    public void getAcademicProgress() {
        
        if (completedCourses.size() == 0){
            System.out.println("There are no completed courses");
            return;
        }

        double gradeSum = 0; // num
        double creditSum = 0; // den
        double sgpaSum = 0;
        int temp = 1;

        
        for (StudentGrades s: completedCourses){
            String courseName = s.getCourse().getName();
            int courseGrade = s.getGrade();
            int sem = s.getSemester();
            int credits = s.getCourse().getCredits();

            

            if (temp != sem){ //mtlb nya sem start
                
                double sgpa = gradeSum/creditSum;
                sgpaSum += sgpa;

                System.out.println("SGPA: "+ sgpa);

                double cgpa = sgpaSum / temp;
                System.out.println("CGPA: "+ cgpa);

                temp++;

                gradeSum = 0;
                creditSum = 0; 


                System.out.println("---------------------");
            }


            //print

            System.out.println("\nCouse Name:\t"+ courseName);
            System.out.println("Credits:\t"+ credits);
            System.out.println("Grade:\t"+ courseGrade);

            gradeSum += credits * courseGrade;
            creditSum += credits; 

            
        }
        if(!completedCourses.isEmpty()){
            double sgpa = gradeSum/creditSum;
                sgpaSum += sgpa;

                System.out.println("SGPA for this Semester:"+ sgpa);

                double cgpa = sgpaSum / temp;
                System.out.println("CGPA for this Semester:"+ cgpa);
                System.out.println("---------------------");
        }
    
    }
    //5
    public void drop(Course c1, long startTime) throws DropDeadlinePassedException{

        long currTime = System.currentTimeMillis();
        long elapsedTime = currTime - startTime;

        if (elapsedTime >= 30 * 1000){
            throw new DropDeadlinePassedException("Deadline To drop the course has passed");
        }
        
        if (enrolledCourses.remove(c1)) 
            System.out.println(c1.getName() + " removed.");
                    
        else 
            System.out.println(c1.getName() + " not found.");
        
    }
   
    //6
    
    public void viewComplaints(ArrayList<Complaint> complaints){

        boolean bo = false;
        if (!complaintIds.isEmpty())
            System.out.println("List of Complaints");
        for(int complaintId: complaintIds){
            for(Complaint complaint : complaints){

                if(complaint.getId()==complaintId){
                    bo = true;
                    System.out.println("\nComplaint Id: "+ complaintId);
                    System.out.println("Complaint Description: "+ complaint.getDescription());
                    System.out.println("Complaint Status: "+ complaint.getStatus());
                    if(!complaint.getResolutionDetails().equals(""))
                        System.out.println("Resolution Details: "+ complaint.getResolutionDetails());
                }
            }
        }

        if (!bo) System.out.println("No complaints submitted");
    }

    //7
    public void submitComplaint(Complaint complaint){
        if(complaint != null)
            complaintIds.add(complaint.getId());
    }

    //8
    public void addFeedback(Course course){

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter rating for " + course.getName() + " (1-5): ");
        int rating = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Do you want to give textual feedback? (y/n): ");
        String response = scanner.nextLine();

        String comment = "";
        if (response.equals("y")) {
            System.out.print("Enter comment: ");
            comment = scanner.nextLine();
        }

        course.setFeedback(rating, comment);
    }

}




