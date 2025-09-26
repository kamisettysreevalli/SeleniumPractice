package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement((By.id("inputUsername"))).sendKeys("sreevalli"); // id
		driver.findElement((By.name("inputPassword"))).sendKeys("kamisetty"); // name
		driver.findElement((By.className("signInBtn"))).click(); //className
		System.out.println(driver.findElement((By.cssSelector("p.error"))).getText()); //CSS selector
		driver.findElement((By.linkText("Forgot your password?"))).click(); //link text
		Thread.sleep(1000);
		driver.findElement((By.xpath("//input[@placeholder='Name']"))).sendKeys("Rahul");
		driver.findElement((By.cssSelector("input[placeholder='Email']"))).sendKeys("Shetty@rsa.com"); //CSS selector constructive way
		//driver.findElement((By.cssSelector("input[placeholder='Email']"))).clear();
		driver.findElement((By.xpath("//form/input[3]"))).sendKeys("9087128907"); // xpath using only with tagname from parent to child traverse
		driver.findElement((By.cssSelector("button.reset-pwd-btn"))).click();
		System.out.println(driver.findElement(By.cssSelector("p.infoMsg")).getText());
		driver.findElement((By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]"))).click(); //Xpath-parent to child
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys("rahul");
		driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");//CSS Selector using regular exp
		driver.findElement(By.id("chkboxOne")).click();
		driver.findElement(By.xpath("//button[contains(@class, 'submit')]")).click(); // Xpath using regular exp
		
		
		
		
		
		
	}

}
