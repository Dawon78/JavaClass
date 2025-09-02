package days06;

public class Ex0_02 {
	public static void main(String[] args) {
		int i = 2;
		int sum = 0;
		i += i%2 == 1 ? 1 : 0 ;
			while ( i <= 10 ) {
				/*짝수
				if (i % 2 == 1) {
					i++;
					continue;	        	
				}
				*/
				System.out.printf("%d+",i);
				sum += i;
				i+=2;
			}
			System.out.printf("\b=%d",sum);
			
		}
	}


