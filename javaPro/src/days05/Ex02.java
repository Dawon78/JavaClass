package days05;

import java.util.Scanner;

public class Ex02 {

	public static void main(String[] args) {
		int score;
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("점수를 입력하소");
		
		if (!scanner.hasNextInt()) {
			System.out.println("0~100사이의 점수 입력!");
			return;
		}
		
		score = scanner.nextInt();
		char grade = '가';

	    switch (score / 10) {
	    case 10:
		case 9 :
			grade = '수';
			break;
		case 8:
			grade = '우';
		break;
		case 7:
			grade = '미';
		break;
		case 6:
			grade = '양';
		break;
		case 5:
			grade = '가';
			break;
		default:
			break;
	    }	
        System.out.printf("%d은 \"%c\" 이다\n", score, grade);
        scanner.close();
		

	}

}

//
