package Method_Assignments;

public class mask_SensitiveData {
	public static String maskData(String card) {
		if(card==null || card.length()<4)
			return "****";
		else
			return "**** **** **** "+card.substring(card.length() - 4);
	}

}
