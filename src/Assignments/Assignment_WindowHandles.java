package Assignments;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_WindowHandles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/windows");
		String parentwindowID = driver.getWindowHandle();
		driver.findElement(By.cssSelector(".example a")).click();
		
		Set<String>allhandles = driver.getWindowHandles();
		/*
		 * Iterator<String> it = allhandles.iterator(); String parentwindow = it.next();
		 * String childwindow = it.next();
		 */
		
		for(String handle : allhandles)
		{
			if(!handle.equals(parentwindowID))
			{
				driver.switchTo().window(handle);
				break;
			}
		}
		
		String childtext = driver.findElement(By.cssSelector(".example h3")).getText();
		System.out.println(childtext);
		driver.switchTo().window(parentwindowID);
		String parenttext = driver.findElement(By.cssSelector(".example h3")).getText();
		System.out.println(parenttext);
		
	}

}
