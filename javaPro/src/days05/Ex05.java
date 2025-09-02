package days05;

import java.util.Iterator;

/**
 * @author dawon
 * @date 2025. 8. 22. 오후 12:42:03
 * @subject  1~ 10+= 합 출력 
 * @content  1) + 제거
 *           2) 짝수의 합 출력
 *           2+4+6+8+10 = 30
 */
public class Ex05 {

	public static void main(String[] args) {
		
		int sum = 0;
		for (int i = 1; i <= 10; i++) {
			if( i%2 == 0) continue;
			System.out.printf("%d+", i);
			sum = sum+i;		
		}
		System.out.printf("\b=%d", sum);
	}
}













//		int sum = 0;
//		for (int i = 0; i <= 10 ; i+=2) {   // 이부분 중요 외우기
//
//			System.out.printf("%d+", i);
//			sum += i;	
//
//		}
//		System.out.printf("=%d\n", sum);
//	} 
//}

//		int sum = 0;
//		for (int i = 1; i <= 10; i++) {
//
//			if( i % 2 == 0 ) {
//				System.out.printf("%d", i);
//
//				sum = sum + i ;
//				if (i < 10 ) {
//					System.out.printf("+",i);
//				}
//			}
//		}
//		System.out.printf("=%d",sum);
