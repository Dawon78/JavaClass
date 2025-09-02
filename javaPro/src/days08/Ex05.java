package days08;

public class Ex05 {

	public static void main(String[] args) {
		// 1+2+4+7+11+16+22+29+...+??? = ???
        int sum = 0;
		int term = 1;
		int inc = 1;
		
		while (term <= 100) {
			sum += term;
			System.out.printf("%d+",term);
			term += inc++;
		}
		System.out.printf("=%d", sum);
	}

}
