
import java.beans.BeanInfo;
import java.beans.Introspector;
import java.beans.MethodDescriptor;
import java.beans.PropertyDescriptor;

public class IntrospectionExample{
    public static void main(String[] args) {
        try {
            // get bean info for student class
            BeanInfo beanInfo= Introspector.getBeanInfo(Student.class, Object.class);

            // 1. Property decscriptors
            System.out.println("------Properties------");
            for(PropertyDescriptor pd: beanInfo.getPropertyDescriptors()){
                System.out.println("Property Name: "+ pd.getName());
                System.out.println("Property Type: "+ pd.getPropertyType());
                System.out.println("Getter Method: "+ pd.getReadMethod());
                System.out.println("Setter Method: "+ pd.getWriteMethod());
            }


             //1. Method Descriptors
             System.out.println("------Methods------");
            for(MethodDescriptor md: beanInfo.getMethodDescriptors()){
                System.out.println("Method Name: "+ md.getName());
                System.out.println("Method: "+ md.getMethod());
            }
        } catch (Exception e) {
        }
    }
}