package selenium;

public class CoreJavaBrushup2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//String is an object that represents sequence of characters
		// declare string in two ways String literal and using new object
		/* Differences */
		// In String literal, Same multiple values assigning to different variable, then it won't create new object and it refers to existing object
		// Creation of string using new object - no matter whether the same or different value, it's always creates and stores in a new object
		
		
		String s = "Sreevalli Quality Assurance"; //String literal
		
		//using new object
		String s1 = new String("Kamisetty");
		String s2 = new String("Kamisetty");
		
		//Split the string and print
		String[] splitarray = s.split(" ");
		for(int i =0; i<splitarray.length;i++) // split the array and print the words in a string
		{
			System.out.println(splitarray[i]);
		}
		
		System.out.println("*****************************");
		
		for(int i =splitarray.length-1; i>=0;i--) // split the array and print the words in a string
		{
			System.out.println(splitarray[i]);
		}
		
		System.out.println("*****************************");
		
		for(int i =0; i<s.length();i++) // print the characters of a string
		{
			System.out.println(s.charAt(i));
		}
		
		System.out.println("*****************************");
		
		for(int i =s.length()-1; i>=0;i--) // reverse the characters of a string
		{
			System.out.println(s.charAt(i));
		}
	}

}
