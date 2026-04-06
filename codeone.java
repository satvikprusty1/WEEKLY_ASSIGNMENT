import java.util.Scanner;
public class codeone {
    public static void main(String[] args){
        double numone;
        double numtwo;
        double sum, diff, multiply, divide;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        numone = input.nextDouble();
        System.out.print("Enter second number: ");
        numtwo = input.nextDouble();

        sum = numone + numtwo;
        diff = numone - numtwo;
        multiply = numone * numtwo;
        divide = numone / numtwo;
        
        System.out.println("Addition: "+ sum);
        System.out.println("Substraction: "+ diff);
        System.out.println("Multiplication: "+ multiply);
        System.out.println("Division: "+ divide);

        
    }
    
}
