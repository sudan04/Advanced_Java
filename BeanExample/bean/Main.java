public class Main{
    public static void main(String[] args) {
        Student student= new Student();

        student.setName("Sudan");
        student.setFaculty("Bca");
        student.setAge(21);

        System.out.println(student.getName());
        System.out.println(student.getFaculty());
        System.out.println(student.getAge());
    }
}