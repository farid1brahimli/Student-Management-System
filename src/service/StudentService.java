package service;

import exception.StudentNotFoundException;
import model.Student;
import util.Logger;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private List<Student> students = new ArrayList<>();
    private Logger logger = Logger.getInstance();

    //Add Student
    public void addStudent(Student student) {
        students.add(student);
        logger.log("Adding student: " + student);
    }

    //Student By Id
    public Student studentFindById(int id) {
        return students.stream()
                .filter(n -> n.getStudentId() == id)
                .findFirst()
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
    }

    //Show All Student
    public void showAllStudents() {
        students.stream().forEach(n -> System.out.println(n.getInfo()));
    }

    //Delete Student By Id
    public void deleteStudentById(int id) {
        Student student = studentFindById(id);
        students.remove(student);
        logger.log("Deleting student: " + student);
    }
}
