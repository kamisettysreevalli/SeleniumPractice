package javaFeatures;

/*
 * copy constructor is passed with another object which copies the data available from the passed object to the newly created object.
 */
public class CopyConstructor {

	int a;
	String name;

	CopyConstructor(int a, String name) {
		this.a = a;
		this.name = name;
	}

	CopyConstructor(CopyConstructor obj) {
		this.a = obj.a;
		this.name = obj.name;
	}

	public static void main(String[] args) {

		// This would invoke the parameterized constructor
		System.out.println("First Object");
		CopyConstructor cc = new CopyConstructor(12, "Sree");
		System.out.println("GeekName: " + cc.name + " and GeekId: " + cc.a);
		CopyConstructor cc1 = new CopyConstructor(cc);
		System.out.println("Copy Constructor used Second Object");
		System.out.println("GeekName: " + cc1.name + " and GeekId: " + cc1.a);
	}

}
