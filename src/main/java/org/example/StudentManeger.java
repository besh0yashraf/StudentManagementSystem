package org.example;

import java.util.*;


public class StudentManeger {
    private final List<Student> students = new ArrayList();

    public void addStudent (Student student) {
        students.add(student);
    }
    public void viewStudents () {
        for (Student s : students) {
            System.out.println(s);
        }
    }

        public void updateStudent(int id) {
        Scanner in = new Scanner(System.in); // i can write it outside the method if i wanna use it in more than one method.
        boolean found = false;
            for (Student s: students) {
                if (s.getId() == id ) {
                    found = true;
                    System.out.println("hello " + s.getName() + " what do you want to update: " +
                            "\npress 1 for gpa. " +
                            "\npress 2 for name" +
                            "\npress 3 for department");

                    int choice = in.nextInt();
                    in.nextLine();

                    switch (choice)
                    {
                        case 1:
                            System.out.println("enter the new gpa: ");
                            s.setGpa(in.nextFloat());
                            System.out.println(s.toString());
                            break;
                        case 2:
                            System.out.println("enter the new name: ");
                            s.setName(in.nextLine());
                            break;
                        case 3:
                            System.out.println("enter the new department: ");
                            s.setDepartment(in.nextLine());
                            break;
                        default:
                            System.out.println("Invalid choice");
                            return;
                    }
                    System.out.println("student information updated successfully");
                    System.out.println(s);
                    break;

                }
            }
            if (!found){
            System.out.println("sorry you are not register with us.");
            }
        }

        public void deleteStudent(int id) {
        boolean found = false;
        Iterator <Student> iterator = students.iterator();

            // this way is not the best if you don't remember why ask chat gpt
//        for (Student s: students) {
//            if (s.getId() == id ) {
//                found = true;
//                students.remove(s);
//                System.out.println("the student removed successfully. ");
//                return;
//            }
//        }
            //this is better.
            while (iterator.hasNext()){
                Student s = iterator.next();

                if (s.getId() == id ) {
                    iterator.remove();
                    found = true;
                    System.out.println("the student was removed successfully. ");
                    break;
                }
            }
        if (!found) {
            System.out.println("sorry the student id is not exist. ");
        }
        }

}
