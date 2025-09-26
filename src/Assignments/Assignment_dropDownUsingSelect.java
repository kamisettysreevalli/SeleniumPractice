package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment_dropDownUsingSelect {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.findElement(By.name("name")).sendKeys("Swati");
		driver.findElement(By.name("email")).sendKeys("swatic@gmail.com");
		driver.findElement(By.id("exampleInputPassword1")).sendKeys("practice");
		driver.findElement(By.cssSelector("#exampleCheck1")).click();
		Thread.sleep(1000);
		WebElement gender = driver.findElement(By.id("exampleFormControlSelect1"));
		Select genderselection = new Select(gender);
		genderselection.selectByVisibleText("Female");
		
		driver.findElement(By.xpath("//label[text()='Student']/../input")).click();
		driver.findElement(By.xpath("//label[text()='Date of Birth']/following-sibling::input")).sendKeys("05/15/1992");
		driver.findElement(By.xpath("//input[contains(@class,'success')]")).click();
		Thread.sleep(1000);
		String successmessage = driver.findElement(By.xpath("//div[contains(@class,'alert')]")).getText();
		System.out.println(successmessage);
		

	}

}
