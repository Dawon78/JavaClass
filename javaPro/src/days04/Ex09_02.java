package days04;

import java.util.Scanner;

public class Ex09_02 {

	public static void main(String[] args) {
		// 두 문자열을 비교 (암기)
		 String a = "kenik";
	     String b; // 키보드로 부터 정수를 입력      
	      // a,b 정수값이 같은지 여부를 체크 
	      
	      Scanner scanner = new Scanner(System.in);
	      System.out.print("> b 입력 ? ");
	      b = scanner.next();
	      
	      // System.out.println( a == b ? "문자가 같다": "문자가 다르다");
          // 두 문자열을 비교할 때는 equals() 메서드 사용한다.      
	      System.out.println( a.equals(b) ? "같다": "다르다");
	      System.out.println( a.equalsIgnoreCase(b) ? "같다": "다르다");
	}

}
