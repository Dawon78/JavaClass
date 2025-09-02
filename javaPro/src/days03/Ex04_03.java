package days03;

import java.util.Scanner;

/**
 * @author dawon
 * @date 2025. 8. 20. 오전 11:43:48
 * @subject  p78 키보드로부터 입력처리 
 * @content 1) bufferedReader 클래스
 *          2) Scanner 클래스 사용하자
 */
public class Ex04_03 {

    public static void main(String[] args) {

        String name;
        int kor, eng, mat;

        Scanner scanner = new Scanner(System.in);
        // pattern 문자열이 아니라 실제 구분자(,)를 지정해야 함
        scanner.useDelimiter(",");

        System.out.print(" > 이름,국어,영어,수학 입력: ");
        name = scanner.next();
        kor  = scanner.nextInt();
        eng  = scanner.nextInt();
        mat  = scanner.nextInt();

        System.out.printf("이름: \"%s\"\n"
                        + "  국어: %d\n"
                        + "  영어: %d\n"
                        + "  수학: %d\n" , name, kor, eng, mat);

        scanner.close();
    }

}
