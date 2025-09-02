package days05;

public class Ex06_03 {

	public static void main(String[] args) {
		
	   	 // i  sum        ++i <= 3
	      // 2   2       2 <= 3  T
	      // 3   5       3 <= 3  T
	      // 4   5       4 <= 3  F
	      
          // 2   2      // i++ <= 3
          // 3   5      // 1   3 T
		  // 4   9      // 2   3 T
                        // 3   3 T 
                        // 4   3 F
		
	      // 2+ 3 +4 = 9
	      // 1->2, 2->3, 3->4
		
		
	      int i=1;
	      int sum = 0; 
	      while (i++<=3) {
	         System.out.printf("%d+", i);
	         sum += i;
	      }// while 
	      System.out.printf("\b=%d", sum);
	}
}
