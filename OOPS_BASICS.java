import java.util.Scanner;

class Person {

    private int id;
    private String name;

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void displayRole() {
        System.out.println("I am a person");
    }
}

class Student extends Person {

    private int marks;

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public int getMarks() {
        return marks;
    }

    @Override
    public void displayRole() {
        System.out.println("I am a student");
    }
}

public class OOPS_BASICS {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student[] students = new Student[3];

        for (int i = 0; i < students.length; i++) {

            students[i] = new Student();

            System.out.println("Enter details for Student " + (i + 1));

            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();

            students[i].setId(id);
            students[i].setName(name);
            students[i].setMarks(marks);
        }

        System.out.println("\nStudent Details");

        for (int i = 0; i < students.length; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.println("ID: " + students[i].getId());
            System.out.println("Name: " + students[i].getName());
            System.out.println("Marks: " + students[i].getMarks());

            if (students[i].getMarks() >= 50) {
                System.out.println("Result: Pass");
            } else {
                System.out.println("Result: Fail");
            }

            students[i].displayRole();
        }

        sc.close();
    }
}