package application;

import java.util.Scanner;

public class FibonacciCalculator {

	public long fibonacci(long number) {
		if((number == 0) || (number == 1)) {
			return number;
		} else {
			return fibonacci(number - 1) + fibonacci(number - 2);
		}
	}
	
	public void printFibonnaci(int number) {
		for(int counter = 0; counter <= number; counter++) {
			System.out.printf("Fibonacci de %d é: %d\n", counter, fibonacci(counter));
		}
	}
	
	public static void main(String[] args) {
		
		FibonacciCalculator fibonacci = new FibonacciCalculator();
		Scanner sc = new Scanner(System.in);
		fibonacci.printFibonnaci(sc.nextInt());
		sc.close();
		
	}

}
