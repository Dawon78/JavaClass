package days10;

import java.util.Date;

public class Ex01_02 {

	public static void main(String[] args) {
		// 오늘 날짜를 기준으로 생일이 지났는지 여부 체크
		// 오늘 날짜는 = 2025.09.29
		String [] rrnArr = {
	            "830412-2700001"
	            , "830912-2700001"
	            , "830812-2700001"
	            , "830830-2700001"
	      };
		for (int i = 0; i < rrnArr.length; i++) {
			System.out.println(isBeforeBirthday(rrnArr[i]));
		}
		// 생일이 지나지 않으면 true 반환
		// 생일이 지나면 false 반환
//		boolean b = isBeforBirthday(rrn);
//		System.out.println(b);

	}
    //[1]
//	private static boolean isBeforBirthday(String rrn) {
//		int birthmonth = Integer.parseInt(rrn.substring(2, 4));
//		int birthday = Integer.parseInt(rrn.substring(4, 6));
//		
//		Date today = new Date(); 
//		int todayMonth = today.getMonth() + 1; 
//		int todayDay = today.getDate();
//		
//		if( birthmonth < todayMonth ||
//				(birthmonth == todayMonth && birthday < todayDay))
//			return true;
//			else {
//				
//		return false;
//			}
//	}
	//[2]
	private static boolean isBeforeBirthday(String rrn) {
	      // 412
	      int birthMD = Integer.parseInt( rrn.substring(2, 6) ); 
	      
	      // 오늘날짜의 월/일
	      Date today = new Date(); 
	      int todayMonth = today.getMonth() + 1;  // 800
	      int todayDay = today.getDate(); // 29
	      // 829
	      int todayMD = todayMonth*100 + todayDay;
	      
	      if(  birthMD <  todayMD )
	           return true;
	      else
	           return false;
	   }

}
