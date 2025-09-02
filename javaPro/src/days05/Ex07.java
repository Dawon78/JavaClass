package days05;

public class Ex07 {

	public static void main(String[] args) {
		int i = 11;
		int sum = 0;
		
		do {
			System.out.printf("%d+",i);
			sum = sum+i;		
			i++;
			
		} while (i<=10);
		
		/*
		while (i<=10) {
			System.out.printf("%d+",i);
			sum = sum+i;		
			i++;
		}
        */
		
		System.out.printf("\b=%d", sum);

	}

}
