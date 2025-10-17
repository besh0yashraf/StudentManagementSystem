package org.example;

public class Student {
    private String name;
    private int id;
    private int age;
    private float gpa;
    private String department;

    Student (){}
    Student (String name, int id, int age, float gpa, String department) {
        this.name = name;
        this.id = id;
        this.age = age;
        this.gpa = gpa;
        this.department = department;
    }

    public void setName (String name) { this.name = name; }

    public void setId(int id) { this.id = id; }

    public void setAge(int age) { this.age = age; }

    public  void setGpa (float gpa) {  this.gpa = gpa; }

    public void setDepartment(String departement) {  this.department = department;  }



    public String getName() { return name; }

    public int getId() {
        return id;
    }

    public String getDepartment() {
        return department;
    }

    public float getGpa() {
        return gpa;
    }

    public int getAge() {
        return age;
    }

    public String toString () {
        return "NAME: " + this.name + "\nID: " + this.id +
                "\nDEPARTMENT: " + this.department + "\nGPA: " + this.gpa +
                "\nAGE: " + this.age;
    }


}
