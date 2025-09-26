package selenium;

public class MethodsDemo {
	
	public void getdata()
	{
		System.out.println("method testing");
	}
	
	//Static methods belong to class and once marked the method is static then that methods belongs to class
	
	public static void getdata1()
	{
		System.out.println("method testing");
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodsDemo md = new MethodsDemo();
		md.getdata();
		
		// calling methods from another class
		MethodsDemo2 md2 = new MethodsDemo2();
		md2.getUserdata();
		
		//calling static methods using class name
		
		MethodsDemo.getdata1();
	}

}
