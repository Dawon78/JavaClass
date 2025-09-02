package days07;

import java.io.IOException;

public class Ex03_03 {
	public static void main(String[] args) throws IOException {
		
		
		
		
		for (int i = 0, count = 1; i < 256; i++, count++) {
			System.out.printf("[%c]",(char)i);	
			if (count%10 ==0) {
				System.out.println();
				count = 0;
			}
			
			
			if (i%50 == 49) {
				System.out.println(">엔터치며 계속합니다.");
				System.in.read();
				System.in.skip(System.in.available());
				
			}
		
		}
	}

}
