package days02;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * @author dawon
 * @date 2025. 8. 19. 오후 4:05:15
 * @subject 이름을 키보드로 부터 입력받아서 출력  
 * @content  입력형식)
 *           > 이름 입력 ? _홍길동 엔터
 *           출력형식)
 *           이름 : 홍길동
 *         
 */
public class Ex10 {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
				System.out.println("> 이름 입력 ? " + "_\t" );
				
			    String name = br.readLine();
                System.out.println("> 이름 : " + name);	

	}

}
