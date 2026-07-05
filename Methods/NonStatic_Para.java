package Methods;

public class NonStatic_Para {

	// 3. static method also accept the parameter

	public static void m1(int x, int y, String s) {

		System.out.println(x + y);
		System.out.println("running non-static method with parameter " + x);
		System.out.println(s);
	}

	public static void main(String[] args) {

		NonStatic_Para obj = new NonStatic_Para();
		m1(9, 7, "understood");
	}

}
