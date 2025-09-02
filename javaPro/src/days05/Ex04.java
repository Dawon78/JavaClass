package days05;


/**
 * @author dawon
 * @date 2025. 8. 22. 오후 12:14:36
 * @subject  
 * @content 
 */


public class Ex04 {

	public static void main(String[] args) {
		int sum = 0 ;
		for (int i = 1; i <= 10; i++) {
			//if(i>5) break;
			//if(i==6) break; 같아지면 멈춘다는뜻
			
			//if(i>5) continue;
			if(i==6) continue; //건너뛴다는 뜻
			
			System.out.printf("%d+", i); 
			sum= sum+i;
		}
		System.out.printf("=%d", sum);

	}

}
