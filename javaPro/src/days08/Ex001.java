package days08;

import java.util.Arrays;
import java.util.Random;

public class Ex001 {

	public static void main(String[] args) {
		
		Random rnd = new Random();
		
		int [] lottos = new int [6];
		
		int n , index = 0;
		boolean flag = false;
		
		while (index<6) {
			n = rnd.nextInt(45)+1;
			System.out.println(">>>>>>" + n);
			
			flag = false;
			
			for (int i = 0; i < index; i++) {
				if(lottos[i]==n) {
					flag = true;
					break;
				}
				
			}
			if (!flag) {
				lottos[index++] = n;
				System.out.println(Arrays.toString(lottos) + " / " + index );
			}
			
		}

	}

}
