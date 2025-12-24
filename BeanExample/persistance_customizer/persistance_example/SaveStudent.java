
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;

public class SaveStudent {
    public static void main(String[] args) {
        try {
            Student s= new Student();

            s.setName("Sudan");
            s.setAge(21);

            Student s1= new Student();

            s1.setName("Alice");
            s1.setAge(21);
            
            List<Student> sts= List.of(s,s1);
            
            FileOutputStream fo= new FileOutputStream("studnet.txt");
            ObjectOutputStream os= new ObjectOutputStream(fo);

            os.writeObject(sts);
            os.close();
            System.out.println("Data saved successfully");


            ObjectInputStream oi= new ObjectInputStream(new FileInputStream("studnet.txt"));

            System.out.println(oi.readObject());

            // List<Student> students=(List<Student>) oi.readObject();

            // for (Student ss: students) {
            //     System.out.println(ss);
            // }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
