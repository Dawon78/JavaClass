package days10;

import com.util.RrnUtils;

public class Ex01_03 {

	public static void main(String[] args) {
		String rrn = "830412-2700001";
		System.out.println(rrn);
		
		System.out.println(RrnUtils.isRrnCheck(rrn));
//		5) ㅍ - 검증번호
//	       ㅍ = 11-{(2×ㄱ+3×ㄴ+4×ㄷ+5×ㄹ+6×ㅁ+7×ㅂ+8×ㅅ+9×ㅇ+2×ㅈ+3×ㅊ+4×ㅋ+5×ㅌ) mod 11}
//	       즉, 소괄호 안에 있는 것을 계산한 값을 11로 나눠서 나온 나머지를 11에서 뺀 값이 ㅍ이다. 
//		      (단, 10은 0, 11은 1로 표기한다.)
		
//		String numbers = rrn.replace("-", "");
//		
//		int ㄱ = Integer.parseInt(numbers.substring(0,1));
//		int ㄴ = Integer.parseInt(numbers.substring(1,2));
//		int ㄷ = Integer.parseInt(numbers.substring(2,3));
//		int ㄹ = Integer.parseInt(numbers.substring(3,4));
//		int ㅁ = Integer.parseInt(numbers.substring(4,5));
//		int ㅂ = Integer.parseInt(numbers.substring(5,6));
//		int ㅅ = Integer.parseInt(numbers.substring(6,7));
//		int ㅇ = Integer.parseInt(numbers.substring(7,8));
//		int ㅈ = Integer.parseInt(numbers.substring(8,9));
//		int ㅊ = Integer.parseInt(numbers.substring(9,10));
//		int ㅋ = Integer.parseInt(numbers.substring(10,11));
//		int ㅌ = Integer.parseInt(numbers.substring(11,12));
//		int ㅍ = Integer.parseInt(numbers.substring(12,13));
//		
//		int checkSum = ㅍ = 11-((2*ㄱ+3*ㄴ+4*ㄷ+5*ㄹ+6*ㅁ+7*ㅂ+8*ㅅ+9*ㅇ+2*ㅈ+3*ㅊ+4*ㅋ+5*ㅌ) % 11);
//		if (checkSum == 10) checkSum = 0;
//		else if (checkSum == 11) checkSum = 1;
//
//		if (checkSum == ㅍ) {
//			System.out.println("맞는 주민등록번호입니다.");
//		} else {
//			System.out.println("잘못된 주민등록번호입니다.");
//		}
	}
}
