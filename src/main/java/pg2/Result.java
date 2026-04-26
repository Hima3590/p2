package pg2;

public class Result {
	public static String Eodd(int n) {
		if(n%2==0) {
			return "even";
		}
		else {
			return "odd";
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(Eodd(6));

	}

}
