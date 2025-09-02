package days06;

import java.util.stream.IntStream;

public class Ex_03 {

	public static void main(String[] args) {

		//[람다와 스트림]
		//int sum = IntStream.rangeClosed(1, 10).sum();
		//System.out.println( sum );
		//1~10 홀수의 합
		// (암기)
		//		int sum = IntStream
		//				.rangeClosed(1, 10) 
		//				.filter(n -> n%2!=0)
		//				.sum();
		//		System.out.println( sum );

		// 1~10 정수의 합 출력.
		/*int sum = 0;

		for (int i = 1; i <= 10; i++) {
			System.out.printf("%d+",i);
			sum += i;
		}
		System.out.printf("\b=%d",sum);
		
		*/
		 
//        int sum = 0;
//
//        for (int i = 1; i <= n; i++) {
//            sum += i;
//            if (i == n) {
//                System.out.printf("%d=", i);
//            } else {
//                System.out.printf("%d+", i);
//            }
//        }
//
//        System.out.printf("%d\n", sum);
//
//		
	}

}
