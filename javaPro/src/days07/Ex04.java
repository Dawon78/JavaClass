package days07;

import java.io.IOException;

public class Ex04 {

	public static void main(String[] args) throws IOException {
		
		char ch;
		int input;
		
		System.out.print("> 한 문자 입력 ? "); 
	    input = System.in.read();
		ch = (char)input;
		System.out.println( ch );
		
		 //while (System.in.read() != '\n');
		 System.in.skip( System.in.available());
		
		System.out.print("> 한 문자 입력 ? "); 
	    input = System.in.read();
		ch = (char)input;
		System.out.println( ch );
		
		System.out.println("end");
		
		/*
		Scanner scanner = new Scanner(System.in);      
	      System.out.print("> 한 문자 입력 ? ");      
	      String input = scanner.next();
	      char ch = input.charAt(0);      
	      System.out.printf( "'%c'", (int)ch );
       */
		
	} //main

} //class
