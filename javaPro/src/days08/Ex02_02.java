package days08;

public class Ex02_02 {

    public static void main(String[] args) {
          String rrn = "830412-1700001";
          
          System.out.println(rrn.substring(7));
          System.out.println(rrn.substring(0, 8) + "*".repeat(6));
          //[3] 출력
          int year = Integer.parseInt(rrn.substring(0,2));
          int month = Integer.parseInt(rrn.substring(2,4));
          int day = Integer.parseInt(rrn.substring(4,6));
          
          System.out.printf("생년월일 : %d년 %d월 %d일", year, month, day);
          
          
          
          //[2] 출력
//          String[] rrnArr = rrn.split("-");
//          rrnArr[1] = rrnArr[1].charAt(0)+"*".repeat(7); 
//          System.out.println(rrnArr[0] + "-" + rrnArr[1]);
//          System.out.println(String.join("-", rrnArr));  // 830412-*******
      	
    	  //[1] 출력
//          String rrn = "830412-1700001";
//          String[] rrnArr = rrn.split("-");
//          rrnArr[1] = "*".repeat(7); 
//          System.out.println(rrnArr[0] + "-" + rrnArr[1]);
//          System.out.println(String.join("-", rrnArr));  // 830412-*******
    }
}
