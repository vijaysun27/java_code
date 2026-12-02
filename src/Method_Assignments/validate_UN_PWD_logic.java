package Method_Assignments;

public class validate_UN_PWD_logic {
	public static boolean isValidLogin(String username, String password) {
		if(username==null || username.isBlank())
			return false;
		if(password==null || password.length()<8)
			return false;
		else
			return true;
	}

}
