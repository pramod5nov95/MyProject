package Methods;

public class StaticVar_StaticMethod {

	// static variable in static method

	static int x = 11;

	public static void m1() {
		System.out.println("static variable in static method :" + x);
	}

	public static void main(String[] args)

	{
		StaticVar_StaticMethod.m1(); // satatic method call in satatic way

		StaticVar_StaticMethod x = new StaticVar_StaticMethod();

		x.m1(); // get warming message static method should accessed in static way still we can
				// execute program

		main(12);
	}

	public static void main(int x) {
		System.out.println("main method with int arguments");

	}
}
