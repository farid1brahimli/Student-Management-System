import model.Grade;
import model.Student;
import service.StudentService;

public class Main {

    public static void main(String[] args) {

        StudentService service = new StudentService();

        Student s1 = new Student("Ali", "Mammadov", 20, 101, Grade.A);
        Student s2 = new Student("Leyla", "Aliyeva", 22, 102, Grade.B);

        //Student add to arrayList
        service.addStudent(s1);
        service.addStudent(s2);

        //Show all students in arraylist
        service.showAllStudents();
//
         //Find student from arrayList
        System.out.println(service.studentFindById(101).getInfo());

        //Delete student from arrayList
        service.deleteStudentById(102);
        service.showAllStudents();

    }
}