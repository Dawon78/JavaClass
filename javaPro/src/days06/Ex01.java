package days06;

import java.util.Random;

public class Ex01 {

	public static void main(String[] args) {

		/*
		for (int i = 1; i <= 6; i++) {
			System.out.println((int)(Math.random() * 45) +1);

		} */

		Random rnd = new Random();

		for (int i = 1; i <= 6; i++) {
			// 1부터 45 사이의 난수 출력
			int num = rnd.nextInt(45) + 1;
			System.out.println(num);
		}

	}

}


