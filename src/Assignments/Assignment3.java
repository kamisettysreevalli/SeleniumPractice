package Assignments;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector("#password")).sendKeys("learning");
		driver.findElement(By.xpath("//span[text()=' User']/following-sibling::span")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='okayBtn']")));
		driver.findElement(By.xpath("//button[@id='okayBtn']")).click();
		
		WebElement dropele = driver.findElement(By.xpath("//select[@class='form-control']"));
		Select option = new Select(dropele);
		option.selectByValue("consult");
		
		driver.findElement(By.xpath("//input[@id='signInBtn']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'card h')]")));
		List<WebElement> items = driver.findElements(By.xpath("//div[contains(@class,'card h')]"));
		
		for(int i=0;i<items.size();i++)
		{
			driver.findElements(By.xpath("//div[contains(@class,'card h')]//button")).get(i).click();
			Thread.sleep(2000);
		}
		
		driver.findElement(By.xpath("//a[@class='nav-link btn btn-primary']")).click();
		String checkouttext = driver.findElement(By.xpath("//button[@class='btn btn-success']")).getText();
		System.out.println(checkouttext);

	}

}
