package days05;

import java.lang.invoke.SwitchPoint;
import java.util.Scanner;

/**
 * @author dawon
 * @date 2025. 8. 22. 오전 10:11:30
 * @subject  제어문
 * @content  1) 조건문 : if 문, if ~ else 문, if ~ else if ~ else if ~ else 문
 *           2) 분기문 : switch문
 */
public class Ex01 {

	public static void main(String[] args) {

		/*
		switch (key) { // key == 주어진변수, 수식
		case value;    // value == 값 , 변수x

		     break;

		default;
		     break;
		}
		 */

		// 정수를 입력받아서 홀 / 짝수 출력 -> switch문 사용.
		int n;

		@SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);
		System.out.print("정수를 입력해주세요");
		n = scanner.nextInt();

		int zero = 0;
		final int ZERO =0;

		String result;
		//JDK 8, 11이하 버전만 사용
		switch ( n % 2 )  {
		//case 0;
		//case ZERO
		case ZERO:
			result = "짝수(Even Number)";
			break;
			//case 1
		default :
			result = "홀수(Odd Number)";
			break;
		}
		// JDK 14 이상 버전만 사용

		//		String result = switch (n % 2) {
		//	    case 0 -> "짝수";
		//	    default -> "홀수";
		//	};
		System.out.printf("%d는 \"%s\"이다", n, result);


	}

}
