 package days04;

import java.util.Scanner;

/**
 * @author dawon
 * @date 2025. 8. 21. 오후 4:36:48
 * @subject  
 * @content 
 */
public class Ex11_02 {
	public static void main(String[] args) {
		//[문제] 점수 입력 (0~100)
		//     수/우/미/양/가
		//     수 90점 <= 점수 <= 100
		//     우 80점 <= 점수 <= 89
		//     미 70점 <= 점수 <= 79
		//     양 60점 <= 점수 <= 69
		//     가 0점 <= 점수 <= 59

        // 출력형식)
		//   95점은 '수'입니다
		int grade;
		
		@SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);
		System.out.print( "점수를 입력해주세요" );
		grade = scanner.nextInt();
		
		if ( 0<=grade && grade <=100) {
			if (grade >= 90 && grade <= 100) {
				System.out.print( grade + "점은 '수'입니다.");
				}
			
			if (grade >= 80 && grade <= 89 ) {
				System.out.print( grade + "점은 '우'입니다.");
				}
			if (grade >= 70 && grade <= 79 ) {
				System.out.print( grade + "점은 '미'입니다.");
				}
			if (grade >= 60 && grade <= 69 ) {
				System.out.print( grade + "점은 '양'입니다.");
				}
			if (grade >= 0 && grade <= 59 ) {
				System.out.print( grade + "점은 '가'입니다.");
				}
			else {
				System.out.println("[알림] 점수 0~100점 !!!");
			}
		}

		
			
		}
		
	}


