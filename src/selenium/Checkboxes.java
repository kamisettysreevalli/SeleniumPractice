package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkboxes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		WebElement box = driver.findElement(By.xpath("//div[@id='flightSearchContainer']/div[@id='discount-checkbox']//input[contains(@id,'friendsandfamily')]"));
		box.click();
		System.out.println(box.isSelected());
		
		//checkboxes size
		System.out.println(driver.findElements(By.xpath("//div[@id='flightSearchContainer']/div[@id='discount-checkbox']//input")).size());
		
		
		
	}

}
