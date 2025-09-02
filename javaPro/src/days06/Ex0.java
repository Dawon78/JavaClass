package days06;

import java.util.Scanner;

public class Ex0 {

	public static void main(String[] args) {
		//		1.아래 실행 결과를 보고 코딩하세요.
		//		실행결과)
		//   1.		for (int i = 1; i <= 10; i++) {
		//			if (i == 10) { System.out.printf("%d - 헬로우 월드\n" ,i);
		//			}
		//			System.out.printf("02%d - 헬로우 월드\n" ,i);
		//	   
		//	2.    
		//	 1) 1~10까지의 홀수의 합을 출력하는 코딩을 하세요 ( for문 사용 )  
		//		int sum = 0;
		//		 for (int i = 1; i <= 10; i++) {
		//			 if (i % 2 == 0) continue;
		//			 sum += i;
		//			 System.out.printf("%d+",i);
		//		}
		//		 System.out.printf("\b=%d",sum);

		//	 2) 1~10까지의 짝수의 합을 출력하는 코딩을 하세요 ( while문 사용 )
		// 		int sum = 0;
		//		int i = 1;
		//		while ( i <= 10 ) {
		//			if (i % 2 == 1) {
		//				i++;
		//				continue;	        	
		//			}
		//			sum += i;
		//			System.out.printf("%d+",i);
		//			i++;
		//		}
		//		System.out.printf("\b=%d",sum);

		//	 3) 국어점수를 입력받아서 수우미양가 출력( if문 사용 )   
		//	       int score;
		//	       Scanner scanner = new Scanner(System.in);
		//	       System.out.println("국어 점수를 입력하세요");
		//	       
		//	       if (!scanner.hasNext()) {
		//	    	   System.out.println("0~100 숫자를 입력!");
		//	    	   return;
		//		}
		//	       score = scanner.nextInt();
		//	       char grade = '가';
		//	       
		//	       
		//	       if (0<= score && score <=100) {
		//	    	   if (score >= 90) grade = '수';
		//	    	   else if(score >= 80) grade = '우';
		//	    	   else if(score >= 70) grade = '미';
		//	    	   else if(score >= 60) grade = '양';
		//	    	   else grade = '가';
		//
		//		}
		//	       System.out.printf("%d점은 \"%c\"입니다!",score ,grade);

		//	 4) 국어점수를 입력받아서 수우미양가 출력( switch문 사용 )   
		//		int score;
		//		Scanner scanner = new Scanner(System.in);
		//		System.out.println("국어 점수를 입력하세요");
		//
		//
		//		if (!scanner.hasNext()) {
		//			System.out.println("0~100 숫자를 입력!");
		//			return;
		//		}
		//		score = scanner.nextInt();
		//		char grade = '가';
		//		
		//		switch (score / 10) {
		//		case 10:
		//			
		//		case 9:
		//			grade = '수';		
		//			break;
		//		case 8:
		//			grade = '우';		
		//		break;
		//		case 7:
		//			grade = '미';		
		//		break;
		//		case 6:
		//			grade = '양';		
		//		break;
		//		default:
		//			grade = '가';
		//		}
		//		System.out.printf("%d점은 \"%c\"입니다!",score ,grade);
		//
		//	3. 0~100 사이의 임의의 정수를 출력하는 코딩
		//	 1) Math.random() 사용
		//	 2) Random 클래스 사용 
		//	 
		//	6. 로또번호를 6개 출력하는 코딩.  

		//   1.		for (int i = 1; i <= 10; i++) {
		//			if (i == 10) { System.out.printf("%d - 헬로우 월드\n" ,i);
		//			}
		//			System.out.printf("0%d - 헬로우 월드\n" ,i);
		//			
		//		}
		//	 2-1
		//		int sum = 0;
		//		 for (int i = 1; i <= 10; i++) {
		//			 if (i % 2 == 0) continue;
		//			 sum += i;
		//			 System.out.printf("%d+",i);
		//		}
		//		 System.out.printf("\b=%d",sum);

		//    2-2
		// 		int sum = 0;
		//		int i = 1;
		//		while ( i <= 10 ) {
		//			if (i % 2 == 1) {
		//				i++;
		//				continue;	        	
		//			}
		//			sum += i;
		//			System.out.printf("%d+",i);
		//			i++;
		//		}
		//		System.out.printf("\b=%d",sum);


		//      	2-3
		//		       int score;
		//		       Scanner scanner = new Scanner(System.in);
		//		       System.out.println("국어 점수를 입력하세요");
		//		       
		//		       if (!scanner.hasNext()) {
		//		    	   System.out.println("0~100 숫자를 입력!");
		//		    	   return;
		//			}
		//		       score = scanner.nextInt();
		//		       char grade = '가';
		//		       
		//		       
		//		       if (0<= score && score <=100) {
		//		    	   if (score >= 90) grade = '수';
		//		    	   else if(score >= 80) grade = '우';
		//		    	   else if(score >= 70) grade = '미';
		//		    	   else if(score >= 60) grade = '양';
		//		    	   else grade = '가';
		//   
		//			}
		//		       System.out.printf("%d점은 \"%c\"입니다!",score ,grade);
		//		       

		int score;
		Scanner scanner = new Scanner(System.in);
		System.out.println("국어 점수를 입력하세요");


		if (!scanner.hasNext()) {
			System.out.println("0~100 숫자를 입력!");
			return;
		}
		score = scanner.nextInt();
		char grade = '가';

		switch (score / 10) {
		case 10:

		case 9:
			grade = '수';		
			break;
		case 8:
			grade = '우';		
			break;
		case 7:
			grade = '미';		
			break;
		case 6:
			grade = '양';		
			break;
		default:
			grade = '가';
		}
		System.out.printf("%d점은 \"%c\"입니다!",score ,grade);
	}

}
