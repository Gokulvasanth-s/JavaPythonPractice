public class Student {

    // 1. Static variable: one copy shared by all students
    static int count = 0;
    static String schoolName;

    // 2. Instance variables: each student has its own copy
    String name;
    int age;

    // 3. Static block: runs ONCE when the class is loaded (before main)
    static {
        schoolName = "Springfield High";
        System.out.println("[static block] class loaded, school = " + schoolName);
    }

    // 4. Instance block: runs on EVERY 'new', before the constructor body
    {
        count++;
        System.out.println("[instance block] creating student #" + count);
    }

    // 5. Constructors (overloaded)
    Student() {
        this("Unknown", 0);          // calls the other constructor; must be the first line
        System.out.println("[no-arg constructor]");
    }

    Student(String name, int age) {
        this.name = name;            // 'this.name' = instance variable, 'name' = parameter
        this.age = age;
        System.out.println("[constructor] " + name + " created");
    }

    // 6. Instance method: can use instance AND static members
    void introduce() {
        System.out.println("Hi, I'm " + name + ", age " + age + ", from " + schoolName);
    }

    // 7. Static method: belongs to the class, cannot use 'name' or 'this' directly
    static void showCount() {
        System.out.println("Total students: " + count);
        // System.out.println(name);  // compile error: non-static variable from static context
    }

    // 8. Static nested class
    static class Address {
        String city;
        Address(String city) { this.city = city; }
    }

    public static void main(String[] args) {
        System.out.println("[main] started");

        Student s1 = new Student("Gokul", 30);
        Student s2 = new Student();

        s1.introduce();
        s2.introduce();

        Student.showCount();                 // call static method on the class

        Address home = new Address("Chicago");
        System.out.println(s1.name + " lives in " + home.city);
    }
}
