package days09;

public class Ex04 {

	public static void main(String[] args) {
	      int x = 10, y = 20;
	      
	      System.out.printf("1. x=%d, y=%d\n", x, y);
	      
	      {
	    	  int[] changed = change(x,y);
	    	  x = changed[0];
	    	  y = changed[1];

	      }
	      
	      System.out.printf("2. x=%d, y=%d\n", x, y);
	}
    public static int[] change(int x, int y) {
        int temp = x;
        x = y;
        y = temp;
        return new int[] { x, y };
		
	}

}
