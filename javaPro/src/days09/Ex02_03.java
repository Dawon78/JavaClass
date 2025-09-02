package days09;

import com.util.MyCalendar;

public class Ex02_03 {
	

	public static void main(String[] args) {
//		//1900 ~ 1950 윤년 체크
//		int count = 0;
//		for (int i = 1; i <= 2025; i++) {			
//					if(MyCalendar.isLeapYear(i)) count++;
//		}
//		System.out.print(count);
		
		int count = 2025/4 - 2025/100 + 2025/400;
		System.out.println(count);
	}
}
