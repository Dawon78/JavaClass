package days07;

public class Ex05_02 {
	public static void main(String[] args) {

		for (int i = 1; i <= 9; i++) {
			for (int dan = 2; dan <= 9; dan++) {
				//System.out.printf("[%d단]:",dan);
				System.out.printf("%d * %d = %02d ",dan,i,dan*i);

			}
			System.out.println();
		}

	}
}
