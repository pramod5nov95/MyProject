package Methods;

public class InstanceVar_LocVar_Sname {

	int x = 10;

	public void m1() {
		int x = 20;

		System.out.println(x);
		System.out.println(this.x);

	}

	public static void main(String[] args) {

		InstanceVar_LocVar_Sname obj1 = new InstanceVar_LocVar_Sname();
		obj1.m1();
	}

}
