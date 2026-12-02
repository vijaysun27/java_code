package Method_Assignments;

public class test_Method {
	public static void main(String[] args) {
		
//		boolean result_tc1 = validate_UN_PWD_logic.isValidLogin("login123","12345678");
//		System.out.println("TC1 Result: "+(result_tc1?"Pass":"Fail"));
//		
//		boolean result_tc2 = validate_UN_PWD_logic.isValidLogin("","12345678");
//		System.out.println("TC2 Result: "+(result_tc2?"Pass":"Fail"));
//		
//		boolean result_tc3 = validate_UN_PWD_logic.isValidLogin("login123","1234567");
//		System.out.println("TC3 Result: "+(result_tc3?"Pass":"Fail"));
//		
//		boolean result_tc4 = validate_UN_PWD_logic.isValidLogin("login123","");
//		System.out.println("TC4 Result: "+(result_tc4?"Pass":"Fail"));
//		
//		boolean result_tc5 = validate_UN_PWD_logic.isValidLogin("","");
//		System.out.println("TC5 Result: "+(result_tc5?"Pass":"Fail"));
		
//		boolean result_tc6 = reusable_price_validation.isPriceValid(90.10,90.01,0.10);
//		System.out.println("TC6 Result: "+(result_tc6?"Pass":"Fail"));
		
//		for(int attempt=1;attempt<=3;attempt++) {
//			boolean retry = retry_decision.shouldRetry(attempt, 3, true);
//			System.out.println("Attempt: "+attempt+" "+"Retry: "+retry);
//		}
		
		String card_data = mask_SensitiveData.maskData("1234123412340000");
		System.out.println("Your card last 4 digits: "+card_data);
	}

}
