

import java.util.*;

class InvalidLoginException extends Exception {
    public InvalidLoginException(String message) {
        super(message);
    }
}

public class Main {


    static long startingtime = System.currentTimeMillis();

    static ArrayList<Student> studAlreadyInSys = new ArrayList<>();
    static ArrayList<Professor> profAlreadyInSys = new ArrayList<>();
    static ArrayList<Course> allCourses = new ArrayList<>();
    static ArrayList<Complaint> allComplaints = new ArrayList<>();
    
    static Scanner in = new Scanner(System.in); 

    static Student studenetLogin() throws InvalidLoginException{
        System.out.println("\n                Enter Username\n");
        String username = in.nextLine();
        System.out.println("                Enter password");
        String password = in.nextLine();
        for (Student stu : studAlreadyInSys) {
            if (stu.getPassword().equals(password) && stu.getUsername().equals(username))
                return stu; // correct. login ho gya
        }
        
        throw new InvalidLoginException("Invalid username or password");
    }

    static Student studenetSignUp() {
        Student student = new Student();
        while (true) {
            System.out.println("                Enter Username");
            student.setUsername(in.nextLine());
            boolean found = false;
            for (Student stu : studAlreadyInSys) {
                if (stu.getUsername().equals(student.getUsername()))
                    found = true;
            }
            if (found)
                System.out.println("\n                Username already exists");
            else
                break;
        }
        System.out.println("                Enter Password");
        student.setPassword(in.nextLine());
        System.out.println("\n                Enter Name\n");
        student.setName(in.nextLine());
        System.out.println("                Enter Contact");
        student.setContact(in.nextLine());

        return student;
    }

    static void StudentMode() {
        Student loggedInStudent = null;
        while (true) {
            System.out.println("\n                Available Options\n");
            System.out.println("                0. Exit");
            System.out.println("                1. Login");
            System.out.println("                2. Sign Up");
            System.out.print("Choose (0/1/2): ");
            int choice = in.nextInt();
            in.nextLine(); 
            
            if (choice == 0)
                return;
                
            switch (choice) {
                case 1:
                    try {
                        loggedInStudent = studenetLogin();
                    } 
                    catch (InvalidLoginException err) {
                        System.out.println(err.getMessage()); 
                        return;
                    }
                    break;
                case 2:
                    loggedInStudent = studenetSignUp();
                    if (loggedInStudent != null) {
                        studAlreadyInSys.add(loggedInStudent);
                    }
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
                    
            }
            break;

        }



        while (true) {
            // Menu
            System.out.println("\n                Available Options\n");
            System.out.println("                1. View Courses");
            System.out.println("                2. Register for Courses");
            System.out.println("                3. Drop Course");
            System.out.println("                4. View Schedule");
            System.out.println("                5. Track Academic Progress");
            System.out.println("                6. Submit Complaint");
            System.out.println("                7. View Complaints");
            System.out.println("                8. Give Feedback\n");
            System.out.print("Choose (0/1/2/3/4/5/6/7/8): ");
            
            int a = in.nextInt();
            in.nextLine(); 
            
            switch (a) {
                case 1:
                    loggedInStudent.viewCourses(allCourses);
                    break;

                case 2:
                    loggedInStudent.viewCourses(allCourses);
                    System.out.print("Choose course code for registration: ");
                    
                    int cId = in.nextInt();
                    
                    boolean flag = false;
                    for (Course course : allCourses) {
                        if (course.getCode() == cId) {
                            try {
                                loggedInStudent.registerCourse(course);
                                
                            } 
                            catch (CourseFullException e) {
                                System.out.println(e.getMessage());
                            }

                            finally{
                                flag = true;
                            }
                        }
                    }
                    if (!flag)
                        System.out.println("Wrong course id entered\n");

                    break;

                case 3:
                    if (!loggedInStudent.getEnrolledCourses().isEmpty()){

                    loggedInStudent.viewCourses(loggedInStudent.getEnrolledCourses());
                    System.out.print("Choose course code to Drop course: ");
                    int dId = in.nextInt();
                    boolean boo = false;
                    in.nextLine(); 
                    for (Course course : loggedInStudent.getEnrolledCourses()) {
                        if (course.getCode() == dId) {
                            try{
                                loggedInStudent.drop(course,startingtime);
                            }

                            catch(DropDeadlinePassedException e){
                                System.out.println(e.getMessage());
                            }
                            
                            
                            finally{
                                boo = true;
                            }
                            
                            
                        }

                        if (!boo) System.out.print("Wrong course code entered. ");
                    }
                    break;
                }

                else System.out.print("No courses to drop");

                    break;
                case 4:
                    loggedInStudent.viewSchedule();
                    break;
                case 5:
                    loggedInStudent.getAcademicProgress();
                    break;
                case 6:
                    System.out.print("Enter complaint description: ");
                    String desc = in.nextLine();
                    
                    Complaint complaint = new Complaint(desc);
                    loggedInStudent.submitComplaint(complaint);
                    allComplaints.add(complaint);
                    break;
                case 7:
                    loggedInStudent.viewComplaints(allComplaints);
                    break;

                case 8:
                    loggedInStudent.viewCourses(loggedInStudent.getEnrolledCourses());
                    System.out.print("Enter course no. to give feedback ");

                    int cn = in.nextInt();

                    boolean bool = false;
                    for (Course course : loggedInStudent.getEnrolledCourses()) {
                        if (course.getCode() == cn) {
                            loggedInStudent.addFeedback(course);
                            bool = true;
                            break;
                        }
                    }
                    if (!bool)
                        System.out.println("Wrong course id entered\n");
                    break;

                case 0:
                    return; 
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        }
    }

    static TeachingAssistant taLogin() throws InvalidLoginException{
        System.out.println("\n                Enter Username\n");
        String username = in.nextLine();
        System.out.println("                Enter password");
        String password = in.nextLine();
        for (Student stu : studAlreadyInSys) {
            if (stu instanceof TeachingAssistant) {
                if (stu.getPassword().equals(password) && stu.getUsername().equals(username))
                    return (TeachingAssistant) stu; // correct. login ho gya
            }
        }
        
        throw new InvalidLoginException("Invalid username or password");
    }

    static TeachingAssistant taSignUp() {

        TeachingAssistant ta = new TeachingAssistant();
        while (true) {
            System.out.println("                Enter Username");
            ta.setUsername(in.nextLine());
            boolean found = false;
            for (Student stu : studAlreadyInSys) {
                if (stu instanceof TeachingAssistant) {
                    if (stu.getUsername().equals(ta.getUsername()))
                        found = true;
                    }
            }
            if (found)
                System.out.println("\n                Username already exists");
            else
                break;
        }
        System.out.println("                Enter Password");
        ta.setPassword(in.nextLine());
        System.out.println("\n                Enter Name\n");
        ta.setName(in.nextLine());
        System.out.println("                Enter Contact");
        ta.setContact(in.nextLine());

        return ta;
    }

    static void TaMode(){

        TeachingAssistant loggedInStudent = null;
        while (true) {
            System.out.println("\n                Available Options\n");
            System.out.println("                0. Exit");
            System.out.println("                1. Login");
            System.out.println("                2. Sign Up");
            System.out.print("Choose (0/1/2): ");
            int choice = in.nextInt();
            in.nextLine(); 
            
            if (choice == 0)
                return;
                
            switch (choice) {
                case 1:
                    try {
                        loggedInStudent = taLogin();
                    } 
                    catch (InvalidLoginException err) {
                        System.out.println(err.getMessage()); 
                        return;
                    }
                    break;
                case 2:
                    loggedInStudent = taSignUp();
                    if (loggedInStudent != null) {
                        studAlreadyInSys.add(loggedInStudent);
                    }
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
                    
            }
            break;

        }

        TeachingAssistant ta = new TeachingAssistant("tanya@iiitd","123","prog","Tanya");

        while (true) {
            // Menu
            System.out.println("\n                Available Options\n");
            System.out.println("                1. View Courses");
            System.out.println("                2. Register for Courses");
            System.out.println("                3. Drop Course");
            System.out.println("                4. View Schedule");
            System.out.println("                5. Track Academic Progress");
            System.out.println("                6. Submit Complaint");
            System.out.println("                7. View Complaints");
            System.out.println("                8. Give Feedback");
            System.out.println("                9. View Student Records");
            System.out.println("                10. Update Student Records\n");
            System.out.print("Choose (0/1/2/3/4/5/6/7/8/9/10): ");
            
            int a = in.nextInt();
            in.nextLine(); 
            
            switch (a) {
                case 1:
                    loggedInStudent.viewCourses(allCourses);
                    break;

                case 2:
                    loggedInStudent.viewCourses(allCourses);
                    System.out.print("Choose course code for registration: ");
                    
                    int cId = in.nextInt();
                    
                    boolean flag = false;
                    for (Course course : allCourses) {
                        if (course.getCode() == cId) {
                            try {
                                loggedInStudent.registerCourse(course);
                                
                            } 
                            catch (CourseFullException e) {
                                System.out.println(e.getMessage());
                            }

                            finally{
                                flag = true;
                            }
                        }
                    }
                    if (!flag)
                        System.out.println("Wrong course id entered\n");

                    break;

                case 3:
                    if (!loggedInStudent.getEnrolledCourses().isEmpty()){

                    loggedInStudent.viewCourses(loggedInStudent.getEnrolledCourses());
                    System.out.print("Choose course code to Drop course: ");
                    int dId = in.nextInt();
                    boolean boo = false;
                    in.nextLine(); 
                    for (Course course : loggedInStudent.getEnrolledCourses()) {
                        if (course.getCode() == dId) {
                            try{
                                loggedInStudent.drop(course,startingtime);
                            }

                            catch(DropDeadlinePassedException e){
                                System.out.println(e.getMessage());
                            }
                            
                            
                            finally{
                                boo = true;
                            }
                            
                            
                        }

                        if (!boo) System.out.print("Wrong course code entered. ");
                    }
                    break;
                }

                else System.out.print("No courses to drop");

                    break;
                case 4:
                    loggedInStudent.viewSchedule();
                    break;
                case 5:
                    loggedInStudent.getAcademicProgress();
                    break;
                case 6:
                    System.out.print("Enter complaint description: ");
                    String desc = in.nextLine();
                    
                    Complaint complaint = new Complaint(desc);
                    loggedInStudent.submitComplaint(complaint);
                    allComplaints.add(complaint);
                    break;
                case 7:
                    loggedInStudent.viewComplaints(allComplaints);
                    break;

                case 8:
                    loggedInStudent.viewCourses(loggedInStudent.getEnrolledCourses());
                    System.out.print("Enter course no. to give feedback ");

                    int cn = in.nextInt();

                    boolean bool = false;
                    for (Course course : loggedInStudent.getEnrolledCourses()) {
                        if (course.getCode() == cn) {
                            loggedInStudent.addFeedback(course);
                            bool = true;
                            break;
                        }
                    }
                    if (!bool)
                        System.out.println("Wrong course id entered\n");
                    break;

                case 9:
                    System.out.println("Existing Students: \n");
                    for (Student s: studAlreadyInSys){
                        if (!(s instanceof TeachingAssistant)) {
                            System.out.println("Student Username: "+ s.getUsername());
                            System.out.println("Student Name: "+ s.getName());
                            System.out.println("\n");
                        }
                    }

                    System.out.println("Enter username: ");
                    // in.nextLine();
                    String un = in.nextLine();
                    // in.nextLine();

                    boolean b = false;

                    for (Student s: studAlreadyInSys){
                        if (!(s instanceof TeachingAssistant)) {
                            if (s.username.equals(un)){
                                loggedInStudent.viewStudentDetails(s);
                                b = true;
                                break;
                            }
                        }
                    }

                    if (b == false)
                        System.out.println("Wrong username entered ");
                    break;   

                case 10:
                    System.out.println("Existing Students: ");
                    for (Student s: studAlreadyInSys){
                        if (!(s instanceof TeachingAssistant)) {
                            System.out.println("Student Username: "+ s.getUsername());
                            System.out.println("Student Name: "+ s.getName());
                            System.out.println("\n");
                        }
                    }

                    System.out.println("Enter username: ");
                    // in.nextLine();
                    String usna = in.nextLine();
                    boolean bo = false;

                    for (Student s: studAlreadyInSys){
                        if (!(s instanceof TeachingAssistant)) {
                            if (s.username.equals(usna)){
                                loggedInStudent.updateStudentDetails(s);
                                bo = true;
                                    break;
                                }
                            }
                    }

                    if (bo == false)
                        System.out.println("Wrong username entered ");

                    break;
                case 0:
                    return; 
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        }
    }

    static Professor professorLogin() {
        System.out.println("\n                Enter Username");
        String username = in.nextLine();
        System.out.println("                Enter password");
        String password = in.nextLine();
        for (Professor prof : profAlreadyInSys) {
            if (prof.getPassword().equals(password) && prof.getUsername().equals(username))
                return prof;
        }
        return null;
    }

    static Professor professorSignUp() {
        Professor professor = new Professor();
        while (true) {
            System.out.println("\n                Enter Username");
            professor.setUsername(in.nextLine());
            boolean found = false;
            for (Professor prof : profAlreadyInSys) {
                if (prof.getUsername().equals(professor.getUsername()))
                    found = true;
            }
            if (found)
                System.out.println("\n                Username already exists\n");
            else
                break;
        }
        System.out.println("                Enter Password");
        professor.setPassword(in.nextLine());
        System.out.println("\n                Enter Name\n");
        professor.setName(in.nextLine());
        System.out.println("                Enter Contact");
        professor.setContact(in.nextLine());
        System.out.println("                Enter Office Hours");
        professor.setOfficeHours(in.nextLine());
        return professor;
    }

    static void ProfessorMode(){

        Professor loggedInProfessor = null;
        while (true) {
            System.out.println("\n                Available Options\n");
            System.out.println("                0. Exit Professor Mode");
            System.out.println("                1. Login");
            System.out.println("                2. Sign Up");
            System.out.print("Choose (0/1/2): ");
            int choice = in.nextInt();
            in.nextLine(); 
            
            boolean isLoginSuccess = false;
            if (choice == 0)
                return;
            switch (choice) {
                case 1:
                    loggedInProfessor = professorLogin();
                    if (loggedInProfessor != null)
                        isLoginSuccess = true;
                    break;
                case 2:
                    loggedInProfessor = professorSignUp();
                    if (loggedInProfessor != null) {
                        isLoginSuccess = true;
                        profAlreadyInSys.add(loggedInProfessor);
                    }
                    break;

                default:
                    System.out.println("Invalid input");
                    break;
            }
            if (isLoginSuccess)
                break;
            else
                System.out.print("Username or password is wrong!!");
        }

        if (loggedInProfessor == null) {
            System.out.print("System Error");
            return;
        }

        while (true) { 
            System.out.println("\n                Available Options\n");
            System.out.println("                1. View your Courses"); //prof ke course
            System.out.println("                2. Update Course");
            System.out.println("                3. Update Office hours");      
            System.out.println("                4. View Enrolled Students");
            System.out.println("                5. View Feedback of Courses\n");
            System.out.print("Choose (1/2/3/4/5/0): ");
            int b = in.nextInt();
            if(b==0)
                return;
            switch(b){

                case 1:
                    loggedInProfessor.viewMyCourses();
                    break;
                case 2:
                    loggedInProfessor.updateCourse(allCourses);
                    break;
                case 3:
                    loggedInProfessor.updateOfficeHours();
                    break;
                case 4:
                    loggedInProfessor.getEnrolledStudents();
                    break;
                case 5:
                    loggedInProfessor.viewFeedback();
                    break;

                default:
                    System.out.println("Invalid input");
                    break;

            }
        }
    }
    
    static void AdministratorMode(){
        // username, contact, password, name
        while (true){
        Admin admin = new Admin("dilip@iiitd","987","dil","Dilip Kumar");

        System.out.println("\n                Available Options\n");
            System.out.println("                1. View Courses");
            System.out.println("                2. Add Course");
            System.out.println("                3. Delete Course");
            System.out.println("                4. View Student Records");
            System.out.println("                5. Update Student Records");
            System.out.println("                6. Assign Professor to Course");
            System.out.println("                7. View Complaints");
            System.out.println("                8. Update Complaint Status");
            System.out.println("                9. Filter Complaints By Status");
            System.out.println("                10. Filter Complaints By Date\n");
            

            System.out.print("Choose (1/2/3/4/5/6/7/8/9/10): ");

            Scanner in = new Scanner(System.in);
            int a = in.nextInt();

            switch (a) {
                case 1:
                    // view all courses list
                    admin.viewCourses(allCourses);
                    break;


                case 2:
                    // add course; 
                    admin.addCourse(profAlreadyInSys, allCourses);     
                    break;

                case 3:
                    //delete course

                    System.out.println(" All Courses List\n");
                    admin.viewCourses(allCourses);

                    System.out.println("Enter course code for the course to delete");
                    int id = in.nextInt();

                    Course course = null;

                    for (Course c: allCourses){
                        if (c.getCode() == id){
                            course = c;
                        }
                    }

                    if (course == null){
                        System.out.println("The course with such id does not exist");
                        break;
                    }
                    
                    admin.deleteCourse(studAlreadyInSys, profAlreadyInSys, allCourses, course);
                    break;


                case 4:

                    System.out.println("Existing Students: \n");
                    for (Student s: studAlreadyInSys){
                        System.out.println("Student Username: "+ s.getUsername());
                        System.out.println("Student Name: "+ s.getName());
                        System.out.println("\n");
                    }

                    System.out.println("Enter username: ");
                    in.nextLine();
                    String un = in.nextLine();
                    // in.nextLine();

                    boolean b = false;

                    for (Student s: studAlreadyInSys){
                        if (s.username.equals(un)){
                            admin.viewStudentDetails(s);
                            b = true;
                            break;
                        }
                    }

                    if (b == false)
                        System.out.println("Wrong username entered ");
                    break;
                    
                case 5:
                    
                    System.out.println("Existing Students: ");
                        for (Student s: studAlreadyInSys){
                            System.out.println("Student Username: "+ s.getUsername());
                            System.out.println("Student Name: "+ s.getName());
                            System.out.println("\n");
                        }

                    System.out.println("Enter username: ");
                    in.nextLine();
                    String usna = in.nextLine();
                    boolean bo = false;

                    for (Student s: studAlreadyInSys){
                        if (s.username.equals(usna)){
                            admin.updateStudentDetails(s);
                            bo = true;
                                break;
                            }
                        }

                    if (bo == false)
                        System.out.println("Wrong username entered ");

                    break;


                case 6:

                System.out.println("Existing Professors: ");
                for (Professor p: profAlreadyInSys){
                    System.out.println("Professor Username: "+ p.getUsername());
                    System.out.println("Professor Name: "+ p.getName());
                    System.out.print("\n");
                    
                }
                
                System.out.println("Existing Courses: ");
                for (Course c: allCourses){
                    System.out.println("Course ID: "+ c.getCode());
                    System.out.println("Course Name: "+ c.getName());
                    System.out.print("\n");
                }

                Professor teacher = null;
                System.out.println("Enter username of Prof: ");
                in.nextLine(); //yha 
                    String up = in.nextLine();
                    
                Course subject = null;
                System.out.println("Enter course ID of Course: ");
                in.nextLine(); //yha
                    int ci = in.nextInt();

                
                boolean b1 = false;
                boolean b2 = false;
                
                    for (Professor p: profAlreadyInSys){
                        if (p.username.equals(up)){
                            teacher = p;
                            b1 = true;
                                break;
                            }
                        }

                    for (Course c: allCourses){
                        if (c.getCode() == ci){
                            subject = c;
                            b2 = true;  
                            break; 
                            }
                        }
                    
                    if (b1 && b2){
                        admin.assignProffesorToCourse(subject,teacher);
                        System.out.println("Professor added succesfully\n");
                    }

                    else System.out.println("Wrong Username of Prof or wrong Course ID \n");
                    
                
                    break;

                case 7:
                    admin.viewComplaints(allComplaints);
                    break;

                case 8:
                
                admin.viewComplaints(allComplaints);
                System.out.println("Enter Complaint ID ");
                int cid = in.nextInt();
                boolean flag = false;
                Complaint complaint = null;
                
                for (Complaint comp: allComplaints){
                    if (comp.getId() == cid){
                        complaint = comp;
                        flag = true;   
                        }
                    }
                    if(flag)
                        admin.updateComplaintStatus(complaint);
                    else
                        System.out.println("Wrong Complaint ID ");
                    break;

                case 9:

                    
                    System.out.println("Enter Complaint Status for filtering: ");
                    in.nextLine();
                    String g = in.nextLine();
                    admin.filterComplaintsByStatus(g , allComplaints);
                    
                    
                    break;

                case 10:                    
                    admin.filterComplaintsByDate(allComplaints);       
                    break;


                case 0:
                    return; // Exits the method

                default:
                    System.out.println("Invalid input");
                    break;
            }
        }
}
    
    public static void getInitialRecords(){

        //add Professors
        
        Professor p1 = new Professor("Rajiv@iiitd","9810167895","Prof@1234","Rajiv Ratn");
        p1.setOfficeHours("9:00 AM - 1:00 PM");
        Professor p2 = new Professor("Mohit@iiitd","9810223456","Prof@1234","Mohit Gupta");
        p2.setOfficeHours("12:00 PM - 03:00 PM");
        Professor p3 = new Professor("Sam@iiitd","9810356789","Prof@1234","Sam Curran");
        p3.setOfficeHours("10:00 AM - 02:00 PM");
        Professor p4 = new Professor("Deep@iiitd","98103511789","Prof@1234","Deep Goel");
        p4.setOfficeHours("11:00 AM - 02:00 PM");
        Professor p5 = new Professor("Raghav@iiitd","98189511789","Prof@1234","Raghav");
        p5.setOfficeHours("11:00 AM - 02:00 PM");
       
        //add Courses

        Course c1 = new Course("hci",p1,4,null,"9:00 - 10:30","lhc101","user interactivity",2);
        Course c2 = new Course("ip1",p2,2,null,"10:00 - 11:00","rnd_b203","programming in python",3);
        Course c3 = new Course("ip2",p3,4,c2,"9:00 - 10:30","lhc201","data structures and algorithm",3);
        Course c4 = new Course("m1",p4,4,null,"12:00 - 1:00","lhc102","linear algebra",4);
        Course c5 = new Course("os",p5,4,null,"02:00 - 3:00","lhc101","operating systems",3);

        p1.getCourses().add(c1);
        p2.getCourses().add(c2);
        p3.getCourses().add(c3);
        p4.getCourses().add(c4);
        p5.getCourses().add(c5);


        profAlreadyInSys.addAll(Arrays.asList(p1,p2,p3,p4,p5));
        
        allCourses.addAll(Arrays.asList(c1,c2,c3,c4,c5));
        

        
        Student kashish = new Student("kashish@iiitd","9810135478","pass","Kashish");
        Student ishaan = new Student("ishaan@iiitd","8826","ap","Ishaan");
        Student rohit = new Student("rohit@iiitd","98","code","Rohit");

        TeachingAssistant ta = new TeachingAssistant("tanya@iiitd","123","prog","Tanya");
        
        kashish.getEnrolledCourses().add(allCourses.get(0));
        allCourses.get(0).getStudents().add(kashish);

        ishaan.getEnrolledCourses().add(allCourses.get(0));
        allCourses.get(0).getStudents().add(ishaan);
        ishaan.getEnrolledCourses().add(allCourses.get(1));
        allCourses.get(1).getStudents().add(ishaan);

        rohit.getEnrolledCourses().add(allCourses.get(3));
        allCourses.get(3).getStudents().add(rohit);


        
        studAlreadyInSys.add(ta);
        studAlreadyInSys.add(kashish);
        studAlreadyInSys.add(ishaan);
        studAlreadyInSys.add(rohit);
    }

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in); 
        getInitialRecords();

        while (true) {

            System.out.println("\n---------Welcome to IIITD Food Ordering System---------\n");
            System.out.println();

            
            System.out.println("                -> Enter (1)");
            System.out.println("                -> Exit (0)\n");
            System.out.print("Choose (1/0): ");

            int choice = in.nextInt();

            if (choice == 1) {

                while (true){
                    System.out.println("\n                Login as: \n");
                    System.out.println("                1. Student");
                    System.out.println("                2. Professor");
                    System.out.println("                3. Administrator");
                    System.out.println("                4. Teaching Assistant\n");
                    System.out.print("Choose (0/1/2/3/4): ");

                    int i = in.nextInt();

                    switch (i) {
                        case 0:
                            break;
                        case 1:
                            StudentMode();
                            break;
                        case 2:
                            ProfessorMode();
                            break;
                        case 3:
                            AdministratorMode();
                            break;
                        case 4:
                            TaMode();
                            break;
                        default:
                            System.out.println("Invalid choice. Please enter 1, 2 or 3.");
                            break;
                    }

                    if (i == 0) {
                        break; 
                    }
            }                
            } 

            else if (choice == 0) {
                System.out.println("Exiting the system...");
                break; 
            } 

            else System.out.println("Invalid choice. Please enter 1 to Enter or 0 to Exit.");
                
                
            
        }

        in.close();  
    }
}
