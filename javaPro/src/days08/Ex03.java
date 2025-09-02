package days08;

public class Ex03 {

	public static void main(String[] args) {
		//[정보처리기사 실기]
		// 1 ~ 10 = 55 합 출력 (while문)
		int i=1 ,sum=0;
		int in = 10;
		while (i<=in) {
			if (i%2 ==0) {
				System.out.printf(i==in?"%d":"%d+",i);	
				sum = sum-i;
			}
			else if(i%2 ==1) {
				System.out.printf(i==in?"%d":"%d-",i);	
				sum = sum+i;
			}
			i++;
		}
		System.out.printf("=%d\n",sum);
	}

}
