package days06;

import java.util.Scanner;
import java.util.stream.IntStream;

public class Ex_03_02 {

	public static void main(String[] args) {
		//[문제]
		// 두 정수 n,m을 입력받아서
		// 두 정수 사이의 합을 출력
		// 입력형식)
		// > n,m 입력 ? 2 5 엔터
		// 출력형식)
		// > 2+3+4+5 = 16
		Scanner scanner = new Scanner(System.in);

		//입력
		System.out.print("n,m을 입력해주세요");
		int n = scanner.nextInt(); // 입력 잘못 => 유효성 검사
		int m = scanner.nextInt(); // 입력 잘못 => 유효성 검사
		
		//출력
		//[3]
		int sum =0;
		int min = n > m ? m : n; // Math.min(n,m)
		int max = Math.max(n, m);

		for (int i = min; i <= max; i++) {
			System.out.printf("%d+", i);
			sum += i;
		}
		System.out.printf("\b=%d\n", sum);
		// [2]
		/*
	      if (n > m) {
	         int temp = n;
	         n = m;
	         m = temp;
	      }
	      for (int i = n; i <= m; i++) {
	         System.out.printf("%d+", i);
	         sum += i;
	      }
		 */
		/* [1]
	      if (n > m) {
	         for (int i = n; i >= m; i--) {
	            System.out.printf("%d+", i);
	            sum += i;
	         }
	      } else {
	         for (int i = n; i <= m; i++) {
	            System.out.printf("%d+", i);
	            sum += i;
	         }
	      }
		 */
		//	}
			System.out.printf("\b=%d\n", sum);
	}

}
