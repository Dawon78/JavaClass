package days07;

public class Ex03 {

	public static void main(String[] args) {
		//ASCII 0~255
		// 0~31 제어문자
		// 32~127 일반문자 (
		
		for (int i = 0; i < 256; i++) {
			System.out.printf("[%d(%c)]\n", i , (char)i);
			
		}

	}

}
