package View;
import java.util.Scanner;
import Model.Calc2;

public class Main {

	public static void main(String[] args) {
		
		Calc2 calc = new Calc2();
        Scanner sc = new Scanner(System.in);
        int option;
		

		Object e;
		do {  
		    System.out.println("\n *** CALCULATION *** ");
		    System.out.println("1 - Addition");
		    System.out.println("2 - Subtraction");
		    System.out.println("3 - Division");
		    System.out.println("4 - Multiplication");
		    System.out.println("5 - Reimander");
		    System.out.println("6 - Factorial");
		    System.out.println("7 - Decimal to binary");
		    System.out.println("8 - Decimal to hexadecimal");
		    System.out.println("9 - (N + X%)");
		    System.out.println("10 - (N - X%)");
		    System.out.println("11 - (X% de N)");
		    System.out.println("11 -  Show history");
		    System.out.println("0 - Exit");
		    System.out.print("Choose an option: ");
		    option = sc.nextInt();
		    
         try {
		    switch (option) {
	        case 1 -> {
	            System.out.print("Enter first number: ");
	            double a = sc.nextDouble();
	            System.out.print("Enter second number: ");
	            double b = sc.nextDouble();
	            sc.nextLine();
	            System.out.println("Result: " + calc.sum(a, b));
	            break;
	        }
	        case 2 -> {
	            System.out.print("Enter first number: ");
	            double a = sc.nextDouble();
	            System.out.print("Enter second number: ");
	            double b = sc.nextDouble();
	            sc.nextLine();
	            System.out.println("Result: " + calc.sub(a, b));
	          
	        }
	        case 3 -> {
	            System.out.print("Enter first number: ");
	            double a = sc.nextDouble();
	            System.out.print("Enter second number: ");
	            double b = sc.nextDouble();
	            sc.nextLine();
	            System.out.println("Result: " + calc.mul(a, b));
	            
	        }
	        case 4 -> {
	            System.out.print("Enter first number: ");
	            double a = sc.nextDouble();
	            System.out.print("Enter second number: ");
	            double b = sc.nextDouble();
	            sc.nextLine();
	            System.out.println("Result: " + calc.div(a, b));
	            
	        }
	        case 5 -> {
	            System.out.print("Enter first integer: ");
	            int a = sc.nextInt();
	            System.out.print("Enter second integer: ");
	            int b = sc.nextInt();
	     
	            System.out.println("Result: " + calc.remainder(a, b));

	        }
	        case 6 -> {
	            System.out.print("Enter first integer: ");
	            int n = sc.nextInt();
	            
	            System.out.println("Result: " + calc.factorial(n));
	           
	        }
	        case 7 -> {
	            System.out.print("Enter first integer: ");
	            int n = sc.nextInt();
	            sc.nextLine();
	            System.out.println("Result: " + calc.decimalToBinary(n));
	          
	        }
	        case 8 -> {
	            System.out.print("Digite um número inteiro: ");
	            int n = sc.nextInt();
	            sc.nextLine();
	            System.out.println("Result: " + calc.decimalToHexadecimal(n));
	           
	        }
	        case 9 -> {
	            System.out.print("Digite N: ");
	            double n = sc.nextDouble();
	            System.out.print("Digite X (%): ");
	            double x = sc.nextDouble();
	            sc.nextLine();
	            System.out.println("Resultado: " + calc.addPercentage(n, x));
	           
	        }
	        case 10 -> {
	            System.out.print("Digite N: ");
	            double n = sc.nextDouble();
	            System.out.print("Digite X (%): ");
	            double x = sc.nextDouble();
	            sc.nextLine();
	            System.out.println("Resultado: " + calc.subtractPercentage(n, x));
	          
	        }
	        case 11 -> {
	            System.out.print("Digite N: ");
	            double n = sc.nextDouble();
	            System.out.print("Digite X (%): ");
	            double x = sc.nextDouble();
	            sc.nextLine();
	            System.out.println("Resultado: " + calc.percentageOf(n, x));
	          
	        }
	        case 12 -> {
	        	System.out.println("\n *** History ***");
	        	
	        	for (String op : calc.getLastOperation()) {
	        		System.out.println(op);
	        	}
	        		
	        }
	        case 0 -> System.out.println("Exiting...");
            default -> System.out.println("Invalid option!");
        }
    } catch (Exception e1) {
        System.out.println("Error: " + e1.getMessage());
    }

		}while (option != 0);
    
  		sc.close();
      }
		
} 
	
	