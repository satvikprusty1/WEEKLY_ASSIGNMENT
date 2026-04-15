import java.util.Scanner;
public class codeone {
        public static  void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number1 : ");
            int number1 = sc.nextInt();
            System.out.print("Enter a number2 : ");
            int number2 = sc.nextInt();
            System.out.print("Enter a number3 : ");
            int number3 = sc.nextInt();

            if(number1 < number2 && number1 <number3){
                System.out.println("yes number is the smallest");
            }else{System.out.println("NO its not the smallest");}
                
    
        sc.close();
        }
        
    }
    

