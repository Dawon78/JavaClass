package days02;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * @author dawon
 * @date 2025. 8. 19. 오후 5:21:35
 * @subject  [문제] 키보드로 부터
 * @content 이름, 국어, 영어, 수학 점수를 입력받아서 -> 변수 선언
 *          총점 계산, 평균 계산 -> 변수 선언
 *          출력형식)
 *          홍길동 90 89 100 279 9x.xx
 *          (조건) 국,영,수 자료형 byte로 선언
 *                총점     자료형 byte로 선언
 *                평균          double 로 선언
 */
public class Ex13 {
	
	public static void main(String[] args) throws IOException {
		
	    String name;
	    Byte korea;
	    Byte english;
	    Byte math;
	    short total;
	    double avg;
	 
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		System.out.print("이름은 ?");
		name = br . readLine();
		
		System.out.print("국어 성적은 ?");
		korea = Byte.parseByte(br.readLine());
		
		System.out.print("영어 성적은 ?");
		english = Byte.parseByte(br.readLine());
		
		System.out.print("수학 성적은 ?");
		math = Byte.parseByte(br.readLine());
		
		total = (short) (korea + english + math);
		avg = (double) (total / 3.0);
				
		System.out.println(name + "  " + korea + "  " + english + "  " + math + "  " + total + "  " + avg);
		
	}

}
