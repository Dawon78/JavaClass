package days07;

public class Ex05_05 {

		//2단 3단 4단
		//5단 6단 7단
		//8단 9단
		
	    public static void main(String[] args) {

	        for (int j = 1; j <= 9; j++) {
	            for (int i = 2; i <= 4; i++) {
	                System.out.printf("%d*%d=%02d\t", i, j, i * j);
	            }
	            System.out.println();
	        }

	        System.out.println();

	        for (int j = 1; j <= 9; j++) {
	            for (int i = 5; i <= 7; i++) {
	                System.out.printf("%d*%d=%02d\t", i, j, i * j);
	            }
	            System.out.println();
	        }
	        
	        System.out.println();
	        
	        for (int j = 1; j <= 9; j++) {
	            for (int i = 8; i <= 9; i++) {
	                System.out.printf("%d*%d=%02d\t", i, j, i * j);
	            }
	            System.out.println();
	        }

	    }
	}