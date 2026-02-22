package model;

public abstract class Person {
    private String name;
    private String surname;
    private int age;

    public Person(String name, String surname, int age) {
        this.name = name;
        this.surname = surname;
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public String getFullName() {
        return name + " " + surname;
    }

    public abstract String getInfo();
}

