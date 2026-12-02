package Method_Assignments;



public class reusable_price_validation {
	public static boolean isPriceValid(double actual, double expected, double tolerance) {
		return Math.abs(actual - expected) <= tolerance;
	}

}
