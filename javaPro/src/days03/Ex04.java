package days03;

import java.util.Scanner;

/**
 * @author dawon
 * @date 2025. 8. 20. 오전 11:43:48
 * @subject  p78 키보드로부터 입력처리 
 * @content 1) bufferedReader 클래스
 *          2) Scanner 클래스 사용하자
 */
public class Ex04 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
       
		System.out.print("  > 이름 입력 : ");
		String name = scanner.nextLine();
		System.out.printf("이름: %s\n", name);
	}

}
