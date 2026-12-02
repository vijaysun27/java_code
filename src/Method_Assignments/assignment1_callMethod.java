package Method_Assignments;

public class assignment1_callMethod {
	public static void main(String[] args) {
		boolean even_result = assignment1_methods.isEven(30);
		System.out.println(even_result);
		
		int max_number = assignment1_methods.max(24, 34);
		System.out.println(max_number);
		
		assignment1_methods reverse_text = new assignment1_methods();
		String reversed_text = reverse_text.reverse_string("Be Consistent");
		System.out.println(reversed_text);
	}

}
