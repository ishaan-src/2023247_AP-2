import java.util.*;

public class Professor extends User {

    private String officeHours;
    private ArrayList<Course> courses =  new ArrayList<>();

    

    public Professor(){
        
    }
    public Professor(String username, String contact, String password, String name) {
        super(username, contact, password, name);
    }
    public ArrayList<Course> getCourses() {
        return this.courses;
    }

    public void setCourses(ArrayList<Course> courses) {
        this.courses = courses;
    }

    public String getOfficeHours() {
        return this.officeHours;
    }

    public void setOfficeHours(String officeHours) {
        this.officeHours = officeHours;
    }
    
    public void viewMyCourses(){
        System.out.println("Course List:");
        System.out.println("-----------------------------------------------------");
         System.out.printf("%-5s %-15s %-20s %-10s %-15s %-15s%n", "Code", "Name", "Professor", "Credits", "Prerequisite", "Time");
        System.out.println("-----------------------------------------------------");

        for (Course course : courses) {
            String prereqName = (course.getPrerequisite() != null) ? course.getPrerequisite().getName() : "None";
            System.out.printf("%-5d %-15s %-20s %-10d %-15s %-15s%n",
                course.getCode(), course.getName(), course.getProfessor().getName(), course.getCredits(), prereqName, course.getTime());
        }
        System.out.println("-----------------------------------------------------");
        
    }
    public void updateCourse(ArrayList<Course> allCourses){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Course Code: ");
        int i = in.nextInt();
        Course c = null;
        for(Course course: courses){
            if(i == course.getCode()){
                c = course;
                break;
            }
        }
        if(c==null){
            System.out.println("Wrong Course Code: ");
            return;
        }
        while(true){
            System.out.println("\n                Available Update Options for Course Name "+ c.getName()+"\n");
            System.out.println("                1. syllabus"); //prof ke course
            System.out.println("                2. class timings");
            System.out.println("                3. credits");      
            System.out.println("                4. prerequisites");
            System.out.println("                5. enrollment limits"); 
            System.out.print("Choose (1/2/3/4/5/0): ");
            int b = in.nextInt();
            if(b==0)
                break;
            System.out.println("Enter Updated Value "); 
            in.nextLine();
            String str = in.nextLine();
            
            switch (b) {
                case 1:
                    c.setSyllabus(str);
                    break;
                case 2:
                    c.setTime(str);
                    break;
                case 3:
                    c.setCredits(Integer.parseInt(str));
                    break;
                case 4:
                    Course preReq= null;
                    for(Course course: allCourses){
                        if(course.getCode()== Integer.parseInt(str)){
                            preReq = course;
                            break;
                        }
                    }
                    if(preReq == null){
                        System.out.print("Wrong Course Id");
                    }else{
                        c.setPrerequisite(preReq);
                    }
                    break;
                case 5:
                    c.setEnrollmentLimit(Integer.parseInt(str));
                    break;
                default:
                    System.out.println("Invalid Input");
                    break;
            }
        
        }
    }
    public void updateOfficeHours(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter new Office Hours: ");
        String str = scanner.nextLine();
        scanner.nextLine();
        officeHours = str;
        System.out.println("Office hours updated Successfully");
    }

    public void getEnrolledStudents(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Course Code: ");
        int i = scanner.nextInt();
        Course c = null;
        for(Course course: courses){
            if(i == course.getCode()){
                c = course;
                break;
            }
        }
        if(c==null){
            System.out.println("Wrong Course Code: ");
            return;
        }
        for(Student student : c.getStudents()){
            System.out.println("\n\nStudent Name: "+ student.getName());
            System.out.println("Student Contact: "+ student.getContact());
            student.getAcademicProgress();
        }

    }

    public void viewFeedback(){

        for (Course course : courses) {
            System.out.println("Feedback for course: " + course.getName());
    
            if (course.getFeedbackList().isEmpty()) {
                System.out.println("No feedbacks given.");
            } 
            else {
                ArrayList<Integer> arr1 = new ArrayList<>();
                ArrayList<String> arr2 = new ArrayList<>();
    
                for (Feedback<?> feedback : course.getFeedbackList()) {
                    if (feedback.getFeedback() instanceof Integer) {
                        arr1.add((Integer) feedback.getFeedback());
                    } 
                    else if (feedback.getFeedback() instanceof String) {
                        String comment = (String) feedback.getFeedback();
                        if (!comment.isEmpty()) {  
                            arr2.add(comment);
                        }
                    }
                }
    
                if (!arr1.isEmpty()) {
                    System.out.print("Ratings: ");
                    for (int i = 0; i < arr1.size(); i++) {
                        if (i != arr1.size()-1) System.out.print(arr1.get(i) + ",");
                        else System.out.print(arr1.get(i));
                    }
                    System.out.println(); 
                }
    

                if (!arr2.isEmpty()) {
                    System.out.print("Feedbacks: ");

                    for (int i = 0; i < arr2.size(); i++) {

                        if (i != arr2.size() - 1) System.out.print(arr2.get(i) + ",");
                        else System.out.print(arr2.get(i));
                    }
                    System.out.println();
                }
            }
            System.out.println();
        }
    }

}
