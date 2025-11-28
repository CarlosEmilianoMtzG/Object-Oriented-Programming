import java.util.ArrayList;
import java.util.List;

public class Course {
    String courseName;
    String professorName;
    int year;
    List<Student> enrolledStudents;

    public Course(String courseName, String professorName, int year) {
        this.courseName = courseName;
        this.professorName = professorName;
        this.year = year;
        this.enrolledStudents = new ArrayList<>();
    }

    public void enroll(Student student) {
        enrolledStudents.add(student);
    }

    public void enroll(Student[] students) {
        for (Student student : students) {
            enrolledStudents.add(student);
        }
    }

    public void unEnroll(Student student) {
        if (enrolledStudents.contains(student)) {
            enrolledStudents.remove(student);
        }
    }

    public int countStudents() {
        return enrolledStudents.size();
    }

    public int bestGrade() {
        int maxGrade = 0;
        for (Student student : enrolledStudents) {
            if (student.getGrade() > maxGrade) {
                maxGrade = student.getGrade();
            }
        }
        return maxGrade;
    }

    // Getter para courseName
    public String getCourseName() {
        return courseName;
    }

    // Getter para professorName
    public String getProfessorName() {
        return professorName;
    }

    // Getter para year
    public int getYear() {
        return year;
    }
}