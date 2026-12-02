package Method_Assignments;

public class retry_decision {
	public static boolean shouldRetry(int attempt, int maxAttempts, boolean transientError) {
		return transientError && attempt < maxAttempts;
		}
	

}
