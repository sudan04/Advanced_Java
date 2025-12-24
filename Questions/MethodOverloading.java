class Area {
    double area(double r) {
        return 3.14 * r * r;
    }
    double area(double l, double b) {
        return l * b;
    }
    double area(double a, double b, double c) {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
   
}

public class MethodOverloading{
     public static void main(String[] args) {
        Area obj = new Area();
        System.out.println("Circle: " + obj.area(5));
        System.out.println("Rectangle: " + obj.area(4, 6));
        System.out.println("Triangle: " + obj.area(3, 4, 5));
    }
}