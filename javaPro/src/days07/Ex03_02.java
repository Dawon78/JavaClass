package days07;

public class Ex03_02 {

	public static void main(String[] args) {
		
		int count = 1;
		for (int i = 0; i < 256; i++, count++) {
			// if (i%10==0 && i !=0 )  System.out.println();
			//	System.out.printf("\n");		
			
			System.out.printf("[%c]",(char)i);	
			if (count%10 ==0) {
				System.out.println();
				count = 0;
				
			}
		}
	}
}
