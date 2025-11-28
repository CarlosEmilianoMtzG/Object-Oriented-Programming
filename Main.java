public class Main {
    public static void main(String[] args) {
        System.out.println("=== PRUEBAS DEL SISTEMA ESCOLAR ===\n");

        // Crear estudiantes
        System.out.println("--- Paso 1: Crear estudiantes ---");
        Student student1 = new Student("Juan", "Pérez", 1001, 85, 1);
        Student student2 = new Student("María", "González", 1002, 92, 1);
        Student student3 = new Student("Carlos", "López", 1003, 55, 1);
        Student student4 = new Student("Ana", "Martínez");
        student4.setGrade(78);

        System.out.println("Estudiante 1: ");
        student1.printFullName();
        System.out.println("Estudiante 2: ");
        student2.printFullName();
        System.out.println("Estudiante 3: ");
        student3.printFullName();
        System.out.println("Estudiante 4: ");
        student4.printFullName();
        System.out.println();

        // Crear un curso
        System.out.println("--- Paso 2: Crear un curso ---");
        Course course1 = new Course("Matemáticas", "Dr. García", 1);
        System.out.println("Curso creado: " + course1.getCourseName());
        System.out.println("Profesor: " + course1.getProfessorName());
        System.out.println("Año: " + course1.getYear());
        System.out.println();

        // Matricular estudiantes individuales
        System.out.println("--- Paso 3: Matricular estudiantes individuales ---");
        course1.enroll(student1);
        course1.enroll(student2);
        course1.enroll(student3);
        System.out.println("Total de estudiantes en el curso: " + course1.countStudents());
        System.out.println("Mejor calificación: " + course1.bestGrade());
        System.out.println();

        // Desmatricular un estudiante
        System.out.println("--- Paso 4: Desmatricular un estudiante ---");
        System.out.println("Estudiantes antes: " + course1.countStudents());
        course1.unEnroll(student3);
        System.out.println("Estudiantes después: " + course1.countStudents());
        System.out.println();

        // Matricular múltiples estudiantes con arreglo
        System.out.println("--- Paso 5: Matricular múltiples estudiantes con arreglo ---");
        Course course2 = new Course("Física", "Dra. Rodríguez", 1);
        Student[] studentsArray = {student1, student2, student4};
        course2.enroll(studentsArray);
        System.out.println("Estudiantes en Física: " + course2.countStudents());
        System.out.println("Mejor calificación en Física: " + course2.bestGrade());
        System.out.println();

        // Sobrecarga del método enroll con arreglo de estudiantes
        System.out.println("--- Paso 6: Sobrecarga del método enroll ---");
        Course course3 = new Course("Historia", "Prof. López", 1);
        Student student5 = new Student("Pedro", "Sánchez", 1005, 88, 1);
        Student student6 = new Student("Laura", "Díaz", 1006, 95, 1);
        Student[] moreStudents = {student5, student6, student3};
        course3.enroll(moreStudents);
        System.out.println("Estudiantes en Historia: " + course3.countStudents());
        System.out.println("Mejor calificación en Historia: " + course3.bestGrade());
    }
}