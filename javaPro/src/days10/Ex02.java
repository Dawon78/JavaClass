package days10;

public class Ex02 {

	public static void main(String[] args) {
		// [정보처리기사 실기]
		// 정수 10 -> 2진수 출력 00001010
		int n = 10;
		String result = toBinaryConvert(n);
		System.out.printf("%d - %s\n", n , result);

	}

	private static String toBinaryConvert(int n) {
		int rest;
		String binary = "";
		while( n != 0 ) {
			rest = n%2;
			n=n/2;
			//System.out.println(rest);
			binary = rest + binary;
		}
		return String.format("%s%s", "0".repeat(32-binary.length()) , binary);
	}

}
