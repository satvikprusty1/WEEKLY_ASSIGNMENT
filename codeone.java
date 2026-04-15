import java.util.Scanner;

public class codeone {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your number: ");
        int number = sc.nextInt();

      
        for (int i = 0; i <= number; i++) {
            System.out.println(i);
        }

        
        if (number % 2 == 0) {
            System.out.println("It is even");
        } else {
            System.out.println("It is odd");
        }

        sc.close();
    }
}

