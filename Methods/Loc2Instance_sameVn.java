package Methods;

public class Loc2Instance_sameVn {

	// pass local variable value to instance variable having same variable name

	int y = 10;

	public void m2() {

		int y = 30;

		// System.out.println(y);

		this.y = y; // pass local 2 global

		System.out.println(this.y); // access global variable

	}

	public static void main(String[] args) {

		Loc2Instance_sameVn obj2 = new Loc2Instance_sameVn();
		obj2.m2();

	}

}
