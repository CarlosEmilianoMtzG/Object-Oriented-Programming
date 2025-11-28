public class Student {
    String firstName;
    String lastName;
    int registration;
    int grade;
    int year;

    // Constructor con nombre y apellido
    public Student(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.registration = 0;
        this.grade = 0;
        this.year = 1;
    }

    // Constructor con todos los parámetros
    public Student(String firstName, String lastName, int registration, int grade, int year) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.registration = registration;
        this.grade = grade;
        this.year = year;
    }

    // Constructor con nombre, apellido, matrícula y año
    public Student(String firstName, String lastName, int registration, int year) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.registration = registration;
        this.grade = 0;
        this.year = year;
    }

    public void printFullName() {
        System.out.println(firstName + " " + lastName);
    }

    public boolean isApproved() {
        return grade >= 60;
    }

    public int changeYearIfApproved() {
        if (grade >= 60) {
            year = year + 1;
            System.out.println("Congratulations");
        }
        return year;
    }

    // Getter para grade
    public int getGrade() {
        return grade;
    }

    // Setter para grade
    public void setGrade(int grade) {
        this.grade = grade;
    }
}