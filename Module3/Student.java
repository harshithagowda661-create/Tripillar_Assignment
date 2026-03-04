package Module3;

public class Student {
    String name;
    int marks;

    // Method to display details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {
        Student s1 = new Student();

        s1.name = "Harshitha";
        s1.marks = 85;

        s1.display();
    }
}