package model;

public class Teacher extends Person {

    private double salary;

    public Teacher(String name, String surname, int age, double salary) {
        super(name, surname, age);
        this.salary = salary;
    }

    @Override
    public String getInfo() {
        return "Teacher: " + getFullName() +
                ", Salary: " + salary;
    }
}