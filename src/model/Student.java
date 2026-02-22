package model;

public class Student extends Person {
    private int studentId;
    private Grade grade;

    public Student(String name, String surname, int age, int studentId, Grade grade) {
        super(name, surname, age);
        this.studentId = studentId;
        this.grade = grade;
    }

    public int getStudentId() {
        return studentId;
    }

    @Override
    public String getInfo(){
        return "Student: " + getFullName() +
                "\nage: " + getAge() +
                "\nStudentId: " + getStudentId() +
                "\nGrade: " + grade;
    }

    @Override
    public String toString() {
        return "Student { " +
                "id=" + studentId +
                ", name='" + getFullName() + '\'' +
                ", grade=" + grade +
                " }";
    }
}
