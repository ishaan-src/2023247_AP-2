import java.util.*;

class Feedback<T> {
    private T feedback; // string/int

    public Feedback(T feedback) {
        this.feedback = feedback;
    }

    public T getFeedback() {
        return feedback;
    }

    @Override
    public String toString() {
        return feedback.toString();
    }
}

public class Course {
    private int code;
    private String syllabus;
    private String name;
    private Professor professor;
    private int credits;
    private Course prerequisite;
    private String time;
    private String location;
    private int enrollmentLimit;
    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<Feedback<?>> feedbacks = new ArrayList<>(); 
    private static int counter = 0;
    
    
    public Course(String name, Professor professor, int credits, Course prerequisite, String time, String location, String syllabus, int enrollmentLimit) {
        this.name = name;
        this.professor = professor;
        this.credits = credits;
        this.prerequisite = prerequisite;
        this.time = time;
        this.location = location;
        this.syllabus = syllabus;
        this.enrollmentLimit = enrollmentLimit;
        counter = counter+1;
        this.code = counter;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Professor getProfessor() {
        return this.professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public int getCredits() {
        return this.credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public Course getPrerequisite() {
        return this.prerequisite;
    }

    public void setPrerequisite(Course prerequisite) {
        this.prerequisite = prerequisite;
    }

    public String getTime() {
        return this.time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getLocation() {
        return this.location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
 
    public String getSyllabus() {
        return this.syllabus;
    }

    public void setSyllabus(String syllabus) {
        this.syllabus = syllabus;
    }

    public ArrayList<Student> getStudents() {
        return this.students;
    }

    public void setStudents(ArrayList<Student> students) {
        this.students = students;
    }

    public int getEnrollmentLimit() {
        return this.enrollmentLimit;
    }

    public void setEnrollmentLimit(int enrollmentLimit) {
        this.enrollmentLimit = enrollmentLimit;
    }

    // Setter for feedbackList
    public void setFeedback(int rating, String textualfb) {
        // Store both numeric rating and comment as feedback
        feedbacks.add(new Feedback<>(rating));
        feedbacks.add(new Feedback<>(textualfb)); 
    }

     // Getter for feedbackList
     public ArrayList<Feedback<?>> getFeedbackList() {
        return feedbacks;
    }
}
