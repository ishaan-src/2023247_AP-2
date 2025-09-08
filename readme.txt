ASSIGNMENT - 2

1. A seperate generic Feedback class has been created inside the course class and each subject's feedback is being stored in the feedbacks ArrayList
   whose path is Subject.feedbacks.

An arraylist of feedbacks is maintained which has the objects of class "Feedback" whose data type is unknown -> WILDCARD
        feedbacks.add(new Feedback<>(rating));
        feedbacks.add(new Feedback<>(textualfb)); 

        rating is Integer but textualfb is String but both can be accomodated in the feedback class.

    The feedbacks are anonymous and the student can give feedback only of the enrolled courses.


2. While testing the sytem, kindly adhere to the case sensitivity of hardcoded people.

3. The exception handling could be checked in the following ways:

    -> enter wrong login credentials for hardcoded students (incoorporated in the main itself)
        Used try and catch statements and sent required message as the parameter.

    -> for the course enrollment limit, hci has a limit of 2 and two students have already taken it, try to register it by logging in as rohit.(exception class inside Student class)

    -> For the drop deadline part, i have started the time in main and if someone drops the course within 30 seconds then they can drop otherwise they cannot drop it 
       and the catch block will execute stating the message (The exception class for the same has also been made inside Student class).
       check for the student named ishaan , has username ishaan@iiitd and password ap, now drop course with course id 1 i.e. hci.


4. As mentioned in Assignment 1, the changing and viewing of student records will be done by the admin, so ta is using the same functionalities of admin only.

5. The ta is also a student, so all the functionalities are accessible for the TeachingAssistant class as well because it inherites Student class.
    Now the TA should only be able to update or view student records of students not of themselves or other TAs, this has been ensured, by writing
    if (!(s instanceof TeachingAssistant)) then proceed.

    The ta named tanya is hardcoded in the system now
            TeachingAssistant ta = new TeachingAssistant("tanya@iiitd","123","prog","Tanya");

    A key thing to note is that, as the TeachingAssistant class is a child of Student class it can be added to the ArrayList<Student> without any difficulty.
    That's why the functionality inside admin remains same or the array which maintains which students have taken this course will also remain same.

    



ASSIGNMENT - 1

GENERAL:
1. Username of all three is kept unique while the uniqueness of complaints is done by complaint id and courses by course code.
2. 0 is universal to go to the previous page.

3. THE HARDCODED USERS ALREADY IN THE SYSTEM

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
       
        //add Courses

        Course c1 = new Course("hci",p1,4,null,"9:00 - 10:30","lhc101","user interactivity",2);
        Course c2 = new Course("ip1",p2,2,null,"10:00 - 11:00","rnd_b203","programming in python",3);
        Course c3 = new Course("ip2",p3,4,c2,"9:00 - 10:30","lhc201","data structures and algorithm",3);
        Course c4 = new Course("m1",p4,4,null,"12:00 - 1:00","lhc102","linear algebra",4);

        p1.getCourses().add(c1);
        p2.getCourses().add(c2);
        p3.getCourses().add(c3);
        p4.getCourses().add(c4);

        profAlreadyInSys.addAll(Arrays.asList(p1,p2,p3,p4));
        
        allCourses.addAll(Arrays.asList(c1,c2,c3,c4));
        //add students

        
        Student kashish = new Student("kashish@iiitd","9810135478","pass","Kashish");
        Student ishaan = new Student("ishaan@iiitd","8826","ap","Ishaan");
        
        kashish.getEnrolledCourses().add(allCourses.get(0));
        allCourses.get(0).getStudents().add(kashish);

        ishaan.getEnrolledCourses().add(allCourses.get(0));
        allCourses.get(0).getStudents().add(ishaan);
        ishaan.getEnrolledCourses().add(allCourses.get(1));
        allCourses.get(1).getStudents().add(ishaan);

        

        studAlreadyInSys.add(kashish);
        studAlreadyInSys.add(ishaan);

        There is 1 admin already hardcoded.
        Admin admin = new Admin("dilip@iiitd","987","dil","Dilip Kumar");
    }




Some key Points:
1. When admin is adding a course, the course will be assigned to an existing professor otherwise he would have to enter all the details for the professor as well which the functionality does not suggest.
    Same goes for when prof is assigned to course, it should be an already existing course.

2.  These ArrayList are created inside the main
    static ArrayList<Student> studAlreadyInSys = new ArrayList<>();
    static ArrayList<Professor> profAlreadyInSys = new ArrayList<>();
    static ArrayList<Course> allCourses = new ArrayList<>();
    static ArrayList<Complaint> allComplaints = new ArrayList<>();

3. When admin is updating grades then the student is automatically promoted to the next semester.

4. The professor can only update details of their courses.





OOPS Concepts used:

1. Apart from the User, Student, Professor and Admin class,  Course, Student Grade and Complaint classes are also created with necessary attributes and methods defined in them.

2. The User class implements the CourseSystem interface which requires it to mandatorily implement the printinfo function in it.

3.  The User class has attributes username,  password , contact,  name which is required by all three, thus the STUDENT, ADMIN AND PROFESSOR Inherits this USER class
    its attributes and getter-setters.

4. The User class uses Constructor Overriding which is a type of POLYMORPHISM. Same name -> many forms.

5. All the classes have their necessary attributes termed as private with getter setter ensuring modification in finite manner and not that anyone can change it from outside ensuring encapsulation.

6. Complaints are made unique by course id and the course id is updated by a "static" variable named counter whose value gets updated by 1 everytime the constructor is called and its new value is 
    sent to the complaint id .

     