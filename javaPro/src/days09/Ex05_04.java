package days09;

import java.util.concurrent.RecursiveAction;

public class Ex05_04 {

	public static void main(String[] args) {
		
		double result = pow(2,-3);
//		double result = RecursivePow(2, 3);
		System.out.println(result);
		

	}

	private static double RecursivePow(int i, int j) {
		// TODO Auto-generated method stub
		return 0;
	}

	private static double pow(double b, double p) {
		double result = 1;
		double e = p;
		
		//p = p>0?p:-1*p;
		p = Math.abs(p);
		for (int i = 1; i <= p; i++) {
			result *= b;
		}
		return e > 0 ? result : 1/result;
	}

}
