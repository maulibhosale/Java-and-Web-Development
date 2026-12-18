package mvcdemo;

public class Validator {

	public static boolean validate(String name, String password) {
		if(password.equals("admin")) {
			return true;
		}
		else {
			return false;
		}
	}
}
