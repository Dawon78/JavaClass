package days06;

public class Ex0_1 {

	public static void main(String[] args) {
		int sum = 0;
		int i = 1;
		for (i =1; i<=10 ; i+=2) {
		System.out.printf("%d+",i);
	    sum += i;
	     }
		System.out.printf("=%d",sum);
		
		
//		int sum = 0;
//		int i = 1;
//		for (; ;) {
//			if (i > 10) break;
//			System.out.printf("%d+",i);
//			sum += i++;
//			//i++;
//		}
//		  System.out.printf("=%d",sum);

	}

}
