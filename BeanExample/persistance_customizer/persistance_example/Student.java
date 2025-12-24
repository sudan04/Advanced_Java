
import java.io.Serializable;

public class Student implements Serializable{
    private String name;
    private int age;

    public Student(){}

    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name= name;
    }

    public int getAge(){
        return this.age;
    
    }

    public void setAge(int age){
        this.age= age;
    }


    @Override
    public String toString(){
        return "Student [ Name: " + name + ", Age: " + age + "]";
    }
}
