class Student {

    // Attributes
    int id;
    String name;
    int age;
    String department;

    // Method to display student information
    void displayInfo() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
    }

    public static void main(String[] args) {

        // Creating object
        Student s1 = new Student();

        // Assigning values
        s1.id = 101;
        s1.name = "Dhanam";
        s1.age = 19;
        s1.department = "CSE";

        // Calling method
        s1.displayInfo();
    }
}
