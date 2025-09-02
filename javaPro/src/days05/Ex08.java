package days05;

public class Ex08 {

	public static void main(String[] args) {
		// 홀수의 합 출력 : ( continue문을 사용해서 )
		int i = 1;
		int sum = 0;
		
		while (i<=10) {
			if( i % 2 == 0) {
				i++;
				continue; 
			}
			System.out.printf("%d+",i);
			
			sum += i;
			i++;
			// i+=2; 홀수구하는거
		}
		 System.out.printf("\b=%d", sum);

	}

}
