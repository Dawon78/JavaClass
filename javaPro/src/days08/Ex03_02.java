package days08;

public class Ex03_02 {

	public static void main(String[] args) {

		int i=1 ,sum=0;
		int in = 10;
		//스위치변수 선언
		boolean sw = false;
		
		while (sw) {
			if (i%2 ==0) {
				System.out.printf("%d+",i);	
				sum = sum-i;
				sw = false;
			}
			else {
				System.out.printf(i==in?"%d":"%d-",i);	
				sum += sw?i:-1;
				sw = !sw;
				i++;
			}
		}
		System.out.printf("=%d\n",sum);
	}

}
