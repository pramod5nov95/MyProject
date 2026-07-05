package Methods;

public class Instance2Loc {
	//passing global variable value to local variable value
	int x=15;
	
	public void m()
	{
		int x= 10;
		
		x=this.x;  //pass global (instance) variable value to local variable
		
		System.out.println(x);
	}
	
	public static void main(String[] args) 
	
	{
		//m();
		Instance2Loc obj=new Instance2Loc ();
		obj.m();
	}

}
