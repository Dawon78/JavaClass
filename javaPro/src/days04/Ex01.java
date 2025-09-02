package days04;

import java.util.Scanner;

public class Ex01 {

	public static void main(String[] args) {
		//풀이
		String name = "이창익";
		char grade = 'D';
		double height = 189.89;
		
		
		//김다원 A 189.88
		Scanner scanner = new Scanner(System.in);
		System.out.print("> 이름 학점 키 입력 ? ");
		name = scanner.next();
		String input = scanner.next();
		grade = input.charAt(0);
		height = scanner.nextDouble();
		
		System.out.printf("이름:%s\n학점:%c\n키:%.2f\n", name, grade, height);
		
		//scanner.close();
		
		/* 내가 한 코딩
		String name;
		double cm;
		char grade;
		
		//스캐너 사용해서 이름 ,키 ,학점, 출력 prinf()사용
		Scanner scanner = new Scanner(System.in);
		
		name = scanner.nextLine();
		cm = scanner.nextDouble();
		grade = scanner.nextDouble();
		*/
	}

}
