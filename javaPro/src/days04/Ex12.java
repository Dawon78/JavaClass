package days04;

import java.util.Scanner;

public class Ex12 {

	public static void main(String[] args) {
		int score;
		char grade;
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("국어점수 입력!");
		
		if (!scanner.hasNextInt())
		{ System.out.println("점수는 0~100사이!");
		return;
		}
		
		score = scanner.nextInt();
		
		if (0 <= score && score <= 100) {
			if (score >= 90) grade = '수';
			else if (score >= 80) grade = '미';
			else if (score >= 70) grade = '양';
			else if (score >= 60) grade = '오';
			else grade = '가';
			
			System.out.printf("%d는 %c입니다!", score, grade);
		}
		else { System.out.println("점수는 0~100사이!");
		}
	}

}
