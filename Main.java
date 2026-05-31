
//import a library to handle user input
import java.util.Scanner;

class Student {
    // variables
    String name;
    int age;
    float marks;

    // constructor-assigns the variables to the class
    public Student(String name, int age, float marks) {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    // method-used to display the student details
    public void displaydetails() {
        System.out.println("Name" + name);
        System.out.println("Age" + age);
        System.out.println("Marks" + marks);
    }

    // grading logic
    public void checkmarks() {
        if (marks >= 75) {
            System.out.println("Grade A");
        } else if (marks >= 50) {
            System.out.println("Grade B");
        } else {
            System.out.println("Grade C");
        }
    }
}

// main class-used to run the program
class Main {
    // main method=control the other classes
    public static void main(String[] args) {
        // create a scanner object-asks the user for input
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of students: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for students" + (i + i));
            System.out.println("Enter the name: ");
            String name = sc.nextLine();
            System.out.println("Enter the age: ");
            int age = sc.nextInt();
            System.out.println("Enter the marks: ");
            float marks = sc.nextFloat();
            // create an object for the class-used to execute the class method
            Student s = new Student(name, age, marks);
            s.displaydetails();
            s.checkmarks();
        }
        sc.close();
    }
}