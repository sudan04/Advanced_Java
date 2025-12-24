public class Student {
    String name;
    int roll;
    double marks;

    void read(String n, int r, double m) {
        name = n;
        roll = r;
        marks = m;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.read("Ram", 101, 87.5);
        s.display();
    }
    
}