package days06;

import java.util.Scanner;

/**
 * @author kenik  
 * @date 2025. 8. 25. 오전 11:43:49 
 * @subject   가위(1), 바위(2), 보(3) 게임.
 * @content 
 */ 
public class Ex02 {

    public static void main(String[] args) {

        int com, user = 0; // 컴퓨터, 사용자
        com = (int)(Math.random() * 3) + 1; // 1~3

        Scanner scanner = new Scanner(System.in);

        System.out.print("> user 가위(1)/바위(2)/보(3) 선택 ? ");
        String input = scanner.next();

        String regex = "[1-3]";
        if (input.matches(regex)) {
            user = Integer.parseInt(input); // 문자열 -> 정수 변환
            System.out.printf("> user = %d\n", user);
        } else {
            System.out.println("입력 잘못!! (1~3 숫자만 입력)");
            return; // 잘못된 입력이면 프로그램 종료
        }

        System.out.printf("> com = %d, user = %d\n", com, user);

        // 승부 판별
        switch (com - user) {
            case 0:
                System.out.println("무승부");
                break;
            case 1:
            case -2:
                System.out.println("컴퓨터 승리");
                break;
            case -1:
            case 2:
                System.out.println("사용자 승리");
                break;
        }

        scanner.close();
   } // main

} // class






