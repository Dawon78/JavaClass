package days04;

public class Ex10 {

	public static void main(String[] args) {
		int x = 10, y = 20;
		System.out.printf("1. x=%d, y=%d\n", x, y);
		{
			int temp = x;
			x=y;
			y=x;
		}
		System.out.printf("2. x=%d, y=%d\n", x, y);

	}

}
