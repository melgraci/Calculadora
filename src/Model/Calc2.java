package Model;

import java.util.ArrayList;
import java.util.List;

public class Calc2 {
	
	 
	private List<String> lastOperations;

	public  Calc2() {

	lastOperations = new ArrayList<String>();
}

	public List<String> getLastOperation() {
        return lastOperations;
    }

public double sum(double n1, double n2) {
	double sum = n1 + n2;
		return sum; 
}

public double sub(double n1, double n2) {
	double sub = n1 - n2;
	saveOperation(n1, "-", n2, sub);
	return sub; 
}

public double mul(double n1, double n2) {
	double mul = n1 * n2;
	saveOperation(n1, "*", n2, mul);
	return mul; 
}

public double div (double n1, double n2) {
	if(n1<= 0)
		throw new IllegalArgumentException("Numerador inválido");
	
	if(n2 <=0)
		throw new IllegalArgumentException("Denominador inválido");
	
	double div = n1 / n2;
	saveOperation(n1, "/", n2, div);
	
	return div; 
	 }

	public int remainder(int a, int b) {
	    int result = a % b; 
	    saveOperation(a, "%", b, result);
	    return result;
	}
	   
	public long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Fatorial não definido para negativos.");
        }
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        saveOperation(n, "!", result);
        return result;
    }

    
	public String decimalToBinary(int n) {
        String result = Integer.toBinaryString(n);
        saveOperation(n, " bin", result);
        return result;
    }
    
	public String decimalToHexadecimal(int n) {
        String result = Integer.toHexString(n).toUpperCase();
        saveOperation(n, " hex", result);
        return result;
    }
   
	public double addPercentage(double n, double x) {
        double result = n + (n * (x / 100));
        saveOperation(n, "+ " + x + "%", result);
        return result;
    }

    
	public double subtractPercentage(double n, double x) {
        double result = n - (n * (x / 100));
        saveOperation(n, "- " + x + "%", result);
        return result;
    }

	public double percentageOf(double n, double x) {
        double result = (n * (x / 100));
        saveOperation(x + "% of " + n, "=", result);
        return result;
    }


   


    private void saveOperation(double n1, String operation, double n2, double result) {
        String operationStr = String.format("%.2f %s %.2f = %.2f", n1, operation, n2, result);
        lastOperations.add(operationStr);
    }

    private void saveOperation(double n, String operation, double result) {
        String operationStr = String.format("%.2f %s = %.2f", n, operation, result);
        lastOperations.add(operationStr);
    }

    private void saveOperation(double n, String operation, String result) {
        String operationStr = String.format("%.2f %s = %s", n, operation, result);
        lastOperations.add(operationStr);
    }

    private void saveOperation(String custom, String operation, double result) {
        String operationStr = String.format("%s %s %.2f", custom, operation, result);
        lastOperations.add(operationStr);
    }

}
