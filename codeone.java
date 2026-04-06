import java.util.Scanner;
public class codeone {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base (in cm): ");
        double base = sc.nextDouble();
        System.out.print("Enter height (in cm): ");
        double height = sc.nextDouble();
        double area_cm = 0.5 * base * height;
        double base_in = base / 2.54;
        double height_in = height / 2.54;
        double area_in = 0.5 * base_in * height_in;
        System.out.println("The Area of the triangle in sq cm is " + area_cm);
        System.out.println("The Area of the triangle in sq in is " + area_in);

        
    }
    
}
