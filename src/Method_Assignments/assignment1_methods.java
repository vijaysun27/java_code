package Method_Assignments;

public class assignment1_methods {
	
	public static boolean isEven(int n) {
		return n%2==0;
	}
	
	public static int max(int a, int b) {
		return (a>b)?a:b;
	}
	
	public String reverse_string(String text) {
		return new StringBuilder(text).reverse().toString();
	}

}
