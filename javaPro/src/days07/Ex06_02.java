package days07;

import java.util.Scanner;  

public class Ex06_02 {

   public static void main(String[] args) {
      // 한라인에 10개 + 50라인 출력 후에
      // 엔터치면 계속합니다.
       // 내가품
      // 한글 완성형
       Scanner scanner = new Scanner(System.in);
       
       int count = 0;   
       int lineCount = 0;  

       for (int i = '가'; i <= '힣'; i++) {
           System.out.printf("%c ", i);
           lineCount++;

         if (lineCount ==10) {
        	 System.out.println();
        	 lineCount = 0;
        	 count++;
         }
         if (count == 50) {
             System.out.print("계속하려면 엔터를 누르세요...");
             scanner.nextLine();
             count = 0;
         }
     }

     scanner.close();

      // 모음
      /*
      for (int i = 'ㅏ'; i <= 'ㅣ'; i++) { 
         System.out.printf("[%d('%c')]\n", i, i);
      }
       */

      // 자음
      /*
      for (int i = 'ㄱ'; i <= 'ㅎ'; i++) { 
         System.out.printf("[%d('%c')]\n", i, i);
      }
       */

      /*
      for (int i = 'A'; i <= 'z'; i++) {
         if(91 <= i && i <= 96) continue;
         System.out.printf("[%d('%c')]\n", i, i);
      }
       */

   }

}
