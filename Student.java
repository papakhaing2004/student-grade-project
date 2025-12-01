package src.ParentDashboard;

public class Student {

    private String name;
    private int grade;
    private int attendance;
    private int assignment1;
    private int assignment2;
    private int quiz;
    private int midterm;
    private double finalGrade;

    public Student(String name, int grade, int attendance, int assignment1, int assignment2, int quiz, int midterm) {
        this.name = name;
        this.grade = grade;
        this.attendance = attendance;
        this.assignment1 = assignment1;
        this.assignment2 = assignment2;
        this.quiz = quiz;
        this.midterm = midterm;
    }

    public String getName() { return name; }
    public int getGrade() { return grade; }
    public int getAttendance() { return attendance; }
    public int getAssignment1() { return assignment1; }
    public int getAssignment2() { return assignment2; }
    public int getQuiz() { return quiz; }
    public int getMidterm() { return midterm; }

    // Missing methods FIXED
    public int getQuizScore() { return quiz; }
    public int getMidtermScore() { return midterm; }
    public int getAttendancePercent() { return attendance; }

    public double getFinalGrade() { return finalGrade; }
    public void setFinalGrade(double finalGrade) { this.finalGrade = finalGrade; }

}
