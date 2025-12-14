import java.util.Scanner;
public class Calculatorr {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        boolean keepRunning = true;
        
        while(keepRunning){
            System.out.print("Enter the first number: ");
            double num1 = sc.nextDouble();
            
            System.out.print("Enter the second number: ");
            double num2 =sc.nextDouble();
            
            System.out.print("choose operation (+,-,*,/): ");
            char op = sc.next().charAt(0);
            
            double result;
            
            switch(op) {
                case '+' :
                    result = num1 + num2;
                    System.out.println("result = " + result);
                    break;
                    
                  case '-' :
                    result = num1 - num2;
                    System.out.println("result = " + result);
                    break;  
                    
                case '*' :
                    result = num1 * num2;
                    System.out.println("result = " + result);
                    break;
                    
                case '/' :
                    if (num2==0){
                    System.out.println("Error: cannot divide by zero!");
                }else{
                   result = num1/num2;
                   System.out.println("Result = " + result);
                  }
                 break;
                 
                 default: 
                     System.out.println("invalid operation selected. ");
                }
                  System.out.print("Do you want to continue? (y/n): ");
            char choice = sc.next().charAt(0);

            if (choice == 'n' || choice == 'N') {
                keepRunning = false; 
            }
            
        }
         System.out.println("Calculator exited. Goodbye!");
            
        }
    }