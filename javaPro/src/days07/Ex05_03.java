package days07;

public class Ex05_03 {

	public static void main(String[] args) {
		//		for (int i = 2; i <= 9; i++) {
		//			System.out.printf("%d*%d=%d", i, 1, i*1);
		//		}
		//		System.out.println(); //개행
        for (int j = 1; j <= 9; j++) {
            for (int i = 2; i <= 9; i++) {
                System.out.printf("%d*%d=%02d\t", i, j, i * j);
            }
            System.out.println();	
        }
    }
}
