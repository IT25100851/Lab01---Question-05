class calculator {
public int add (int a, int b) {
		return a+b;
	}
	public int multiply (int a, int b) {
		return a*b;
	}
	public int square (int a) {
		return a*a;
	}
}

public class Q5 {
	public static void main (String[] args) {
		
	calculator calc = new calculator();	
	
	int result01=calc.square(calc.add(calc.multiply(3,4),calc.multiply(5,7)));
	int result02=calc.add(calc.square(calc.add(4,7)),calc.square(calc.add(8,3)));
	
	System.out.println("Result of Question 01 is: " + result01);
	System.out.println("Result of Question 02 is: " + result02);
	
	}
}
