package Module3;

public class DemoConstructor {
    int num;

    // Default Constructor
    DemoConstructor() {
        num = 100;
        System.out.println("Constructor called");
    }

    // Method to display value
    void display() {
        System.out.println("Value of num: " + num);
    }

    public static void main(String[] args) {
        // Creating object - constructor is automatically called
        DemoConstructor obj = new DemoConstructor();

        obj.display();
    }
}