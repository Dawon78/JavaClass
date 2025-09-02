package days03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ex01 {
	public static void main(String[] args) throws NumberFormatException, IOException {

		String name;
		byte kr,en,math;
		short tot = 0;
		double avg = 0;


		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		// alt + 방향키 -> 이동
		// alt + shift + a 화면 넓게
		System.out.print("  > 이름 입력: ");
		name = br.readLine();

		System.out.print("  > 국어 입력: ");
		kr = Byte.parseByte(br.readLine());

		System.out.print("  > 영어 입력: ");
		en = Byte.parseByte(br.readLine());

		System.out.print("  > 수학 입력: ");
		math = Byte.parseByte(br.readLine());

		tot = (short)(kr+en+math);

		avg = (double)tot/3.0;


		System.out.printf("이름: \"%s\"\r\n"
				+ "  국어: %d\n"
				+ "  영어: %d\n"
				+ "  수학: %d\n"
				+ "  총점: %d\n"
				+ "  평균: %.2f", name ,kr ,en ,math, tot, avg);

		// %d 정수 %f 실수 %s 문자열 %b boolean

	}
}


/*자바에서 식별자(identifier)를 명명할 때 지켜야 하는 기본 규칙은 다음과 같습니다:

문자 시작

식별자는 문자(A-Z, a-z), 달러 기호($), 밑줄(_)로 시작해야 합니다.

숫자(0-9)로 시작할 수 없습니다.

문자 조합

첫 글자 이후에는 문자, 숫자, 달러 기호, 밑줄을 사용할 수 있습니다.

예약어 금지

자바 예약어(예: class, int, for 등)는 식별자로 사용할 수 없습니다.

대소문자 구분

자바 식별자는 대소문자를 구분합니다. 예를 들어 myVar와 myvar는 다른 식별자입니다.

공백 및 특수문자 금지

식별자에는 공백이나 특수문자(@, #, % 등)는 사용할 수 없습니다.

길이 제한 없음

길이에 제한은 없지만 너무 길면 가독성이 떨어질 수 있습니다.

예시

올바른 식별자: myVar, _count, $value, num123

잘못된 식별자: 123num (숫자로 시작), my-var (하이픈 포함), class (예약어)*/