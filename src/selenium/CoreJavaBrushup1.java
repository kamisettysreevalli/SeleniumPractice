package selenium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoreJavaBrushup1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/* Variables and it's data types */
		
		int num = 5;
		String name = "Sreevalli";
		boolean mycard = true;
		char letter = 's';
		double deciaml1 = 9.01;
		System.out.println(num +" "+ name +" "+ mycard +" "+ letter +" "+ deciaml1);
		System.out.println("*****************************");
		
		/* Arrays - store more than one value in a single variable */
		
		int[] arr = new int[4];  //declaring the array and assigning values to the array
		arr[0] = 1;
		arr[1] = 2;
		arr[2] = 3;
		arr[3] = 4;
		
		int arr1[] = {1,2,4,5,6,7,8,9,10,122};  // directly assigned the values to the int array
		
		System.out.println(arr1[2]); //printing only one value from the array using index
		
		System.out.println("*****************************");
		
		//print the all values in an array using for loop
		for(int i =0; i< arr.length; i++)
		{
			System.out.println(arr[i]);
		}
		
		System.out.println("*****************************");
		
       String[] myname = {"Sreevalli", "Kamisetty"}; //directly assigned the values to the string array
       for(int i =0; i<myname.length;i++)
       {
    	   System.out.println(myname[i]);
       }
       System.out.println("*****************************");
       
       for(String s:myname) //enhanced for loop (or) for each loop
       {
    	   System.out.println(s);
       }
       
       System.out.println("*****************************");
       
       /* conditional statements inside the loops */
       
       for(int i =0; i<arr1.length;i++)
       {
    	   if(arr1[i]%2 ==0) //check if array is multiple of 2
    	   {
    		   System.out.println(arr1[i]); 
    	   }
    	   else
    	   {
    		   System.out.println(arr1[i] + "is not multiple of 2");
    	   }
       }
       
       /* Array list */
       // arrays size can be set at the beginning or initializing the array, later we can't increase the size of the array
       // arraylist can be dynamically grow the size of an array and it's a class, if want to access the array list methods
       // then we should create a object of the class and access those methods in class
       
       ArrayList<String> a = new ArrayList<String>();
       a.add("Selenium");
       a.add("automation");
       a.add("testing");
       System.out.println("*****************************");
      for(int i =0; i<a.size();i++)
      {
    	  System.out.println(a.get(i));
      }
      
      System.out.println("*****************************");
      
      /* convert arrays to arraylist */
      String[] myname1 = {"Sreevalli", "Kamisetty"};
      List<String> arrlist = Arrays.asList(myname1);
      arrlist.contains("Sreevalli");
       
	}

}
