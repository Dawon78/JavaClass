package days07;

import java.io.IOException;


/**
 * @author dawon
 * @date 2025. 8. 26. 오후 12:09:04
 * @subject  ASCII for 문을 사용해서 출력
 * @content 
 */
public class Ex03_04 {
	public static void main(String[] args) throws IOException {

		for (int i = 0, count = 1, lineNumber = 1; i < 256; i++, count++) {
			
			if(count == 1)System.out.printf("%02d:",lineNumber++); 
			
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
