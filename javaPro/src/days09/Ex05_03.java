package days09;

public class Ex05_03 {

	public static void main(String[] args) {
		int n = 5;
		int result = recursiveFactorial(n);
		System.out.println(result);
	}

	private static int recursiveFactorial(int n) {
	      if ( n == 0 || n == 1)  return 1;  
	      else return n * recursiveFactorial(n-1);
	   }


	private static int factorial(int n) {
		int result = 1;
		for (int i = 1; i <= n; i++) {
			result *= i;
			
		}
		return result;
	}

}
