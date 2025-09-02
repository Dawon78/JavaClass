package days03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Ex01_03 {
	public static void main(String[] args) throws NumberFormatException, IOException {

		String name;
		int kr,en,math;
		int tot = 0;
		double avg = 0;


		Scanner scanner = new Scanner(System.in);
		
		System.out.print("  > 이름, 국어, 영어, 수학 입력: ");
		name = scanner.next();
		kr = scanner.nextInt();		
		en = scanner.nextInt();
		math = scanner.nextInt();

		tot = (kr+en+math);

		avg = (double)tot/3.0;

		System.out.printf("이름: \"%s\"\r\n"
				+ "  국어: %d\n"
				+ "  영어: %d\n"
				+ "  수학: %d\n"
				+ "  총점: %d\n"
				+ "  평균: %.2f", name ,kr ,en ,math, tot, avg);


	}
}

