package days08;

import java.io.IOException;

public class Ex002 {

	public static void main(String[] args) throws IOException {
           for (int i = 0, count = 1, linenumber = 1; i < 256; i++, count++) {
        	   if(count==1) System.out.printf("%02d:",linenumber++);
        	   System.out.printf("[%c]",(char)i);
        	   
        	   if(count%10==0) {
        		   System.out.println();
        		   count =0;
        	   }
        	   
        	   if(i%50==49) {
        	   System.out.println("엔터를 치며 계속");
        	   System.in.read();
        	   System.in.skip(System.in.available());
        	   }
			
		}
	}

}
