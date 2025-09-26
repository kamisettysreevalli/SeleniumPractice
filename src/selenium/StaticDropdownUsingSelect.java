package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaticDropdownUsingSelect {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		WebElement staticdropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		Select sel = new Select(staticdropdown);
		sel.selectByIndex(3);
		System.out.println(sel.getFirstSelectedOption().getText());
		Thread.sleep(1000);
		sel.selectByVisibleText("AED");
		System.out.println(sel.getFirstSelectedOption().getText());
		Thread.sleep(1000);
		sel.selectByValue("INR");
		System.out.println(sel.getFirstSelectedOption().getText());
	}

}
