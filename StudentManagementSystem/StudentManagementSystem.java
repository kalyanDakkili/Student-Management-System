import java.util.*;
public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();  // Creates a list to store many Student objects (Day Scholar / Hosteller)
        while (true) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add Day Scholar");
            System.out.println("2. Add Hosteller");
            System.out.println("3. Display All Students");
            System.out.println("4. Exit");
            // Menu options
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            // Takes choice from user
            sc.nextLine();  // Clears the leftover ENTER key after nextInt()

            switch (choice) {

                // CASE 1: ADD DAY SCHOLAR
                case 1:

                    System.out.print("Enter Name: ");
                    String name1 = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age1 = sc.nextInt();
                    System.out.print("Enter Roll No: ");
                    int rollNo1 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Course: ");
                    String course1 = sc.nextLine();

                    int[] marks1 = new int[3];  // Array to store 3 mark
                    for (int i = 0; i < 3; i++) {
                        System.out.print("Enter mark " + (i + 1) + ": ");
                        marks1[i] = sc.nextInt();
                    }
                    sc.nextLine(); // Clears ENTER
                    System.out.print("Enter Transport Mode: ");
                    String mode = sc.nextLine(); // Reads transport mode (Bus/Train/Walk/Bike/Auto etc.)
                    DayScholar ds = new DayScholar(name1, age1, rollNo1, course1, marks1, mode); // Creates a DayScholar object
                    students.add(ds); // Adds the object to the students list
                    System.out.println("Day Scholar added successfully!");
                    break;

                // CASE 2: ADD HOSTELLER
                case 2:

                    System.out.print("Enter Name: ");
                    String name2 = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age2 = sc.nextInt();
                    System.out.print("Enter Roll No: ");
                    int rollNo2 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Course: ");
                    String course2 = sc.nextLine();
                    int[] marks2 = new int[3]; // Marks array
                    for (int i = 0; i < 3; i++) {
                        System.out.print("Enter mark " + (i + 1) + ": ");
                        marks2[i] = sc.nextInt();
                    }
                    sc.nextLine();
                    System.out.print("Enter Hostel Name: ");
                    String hostelName = sc.nextLine();
                    System.out.print("Enter Room No: ");
                    int roomNo = sc.nextInt();
                    Hosteller hs = new Hosteller(name2, age2, rollNo2, course2, marks2, hostelName, roomNo); // Creates Hosteller object
                    students.add(hs); // Stores it in the list
                    System.out.println("Hosteller added successfully!");
                    break;

                // CASE 3: DISPLAY STUDENTS
                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No students added yet.");
                    } else {
                        System.out.println("\n--- Displaying All Students ---");
                        for (Student s : students) { // For each student in the list (one by one) Take each Student from the list 'students' and store it in 's' temporarily.Then run the code on that student.
                            s.displayRole(); // Prints whether Day Scholar or Hosteller
                            s.printDetails(); // Prints name, age, roll, course, marks, extra info
                            System.out.println("------------------------------");
                        }
                    }
                    break;
                    //for (int i = 0; i < students.size(); i++) {
                //    Student s = students.get(i);
                //}

                // CASE 4: EXIT
                case 4:
                    System.out.println("Exiting system... Thank you!");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}

// ABSTRACT CLASS Person
abstract class Person { // Parent class for Student, DayScholar, Hosteller
    final private String name;
    final private int age; // Stores name and age
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String getName() {
        return name;
    } // Getter for name
    public int getAge() {
        return age;
    } // Getter for age

    public abstract void displayRole(); // Must be implemented by child classes
}

// INTERFACE Printable
interface Printable {  // Interface to force printDetails() in classes
    void printDetails();
}

// STUDENT CLASS

class Student extends Person implements Printable {
    int rollNo;
    String course;
    int[] marks;
    double average;
    char grade;
    // Student details
    public Student(String name, int age, int rollNo, String course, int[] marks) {
        super(name, age); // Calls Person constructor
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        calculateResult(); // Calculates average & grade automatically
    }
    public void calculateResult() {
        int total = marks[0] + marks[1] + marks[2];
        average = total / 3.0; // Calculates average
        // Finds grade based on average
        if (average >= 90)
            System.out.println(grade = 'A');
        else if (average >= 80)
            System.out.println(grade = 'B');
        else if (average >= 70)
            System.out.println(grade = 'C');
        else if (average >= 60)
            System.out.println(grade = 'D');
        else
            System.out.println(grade = 'F');
    }
    public void displayRole() {
        System.out.println("Role: Student");
    }
    public void printDetails() { // Prints common student details
        System.out.println("Student Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Roll No: " + rollNo);
        System.out.println("Course: " + course);
        System.out.println("Average Marks: " + average);
        System.out.println("Grade: " + grade);
    }
}

// DAY SCHOLAR CLASS

class DayScholar extends Student {
    String transportMode; // Extra info for day scholar
    public DayScholar(String name, int age, int rollNo, String course, int[] marks, String mode) {
        super(name, age, rollNo, course, marks); // Calls Student constructor
        this.transportMode = mode;
    }
    public void displayRole() { //Overrides displayRole() to print a specific role.
        System.out.println("Role: Day Scholar");
    }
    public void printDetails() {
        super.printDetails(); // Prints common student info first  ---printDetails() first calls Student.printDetails() to print common info, then prints transport mode.
        System.out.println("Transport Mode: " + transportMode);
    }
}

// HOSTELLER CLASS

class Hosteller extends Student {
    String hostelName;
    int roomNo; // Extra info for hosteller
    public Hosteller(String name, int age, int rollNo, String course, int[] marks, String hostel, int room) {
        super(name, age, rollNo, course, marks); // Calls Student constructor
        this.hostelName = hostel;
        this.roomNo = room;
    }
    public void displayRole() { //Overrides the method to specifically identify the object as a Hosteller
        System.out.println("Role: Hosteller");
    }
    public void printDetails() { //Overrides the method to print common student details, followed by the specialized Hostel Name and Room No
        super.printDetails(); // Prints basic details first
        System.out.println("Hostel Name: " + hostelName);
        System.out.println("Room No: " + roomNo);
    }
}
