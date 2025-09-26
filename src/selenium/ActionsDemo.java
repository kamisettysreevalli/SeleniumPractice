package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		WebElement acntlink = driver.findElement(By.id("nav-link-accountList"));
		Actions ac = new Actions(driver);
		ac.moveToElement(acntlink).contextClick().build().perform(); //right click of element
		
		WebElement search = driver.findElement(By.cssSelector("#twotabsearchtextbox"));
		
		//enter the data in Capital letter and select that data
		ac.moveToElement(search).click().keyDown(Keys.SHIFT).sendKeys("samsung").doubleClick().build().perform();
		
	}

}
