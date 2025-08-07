class Student {
    String name;
    int rollNumber;
    String course;

    Student(String name, int rollNumber, String course) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.course = course;
    }

    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Course: " + course);
    }
}

// Main class
public class CollegeDemo {
    public static void main(String[] args) {
        Student student1 = new Student("Akshayaa", 107, "B.Tech Airtifical Intelligence and Data science");
        student1.displayDetails();

        System.out.println();

        Student student2 = new Student("Rahini", 101, "B.Tech Information Technology");
        student2.displayDetails();
    }
}
