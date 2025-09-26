package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_Autosuggestive_dropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		driver.findElement(By.id("autocomplete")).sendKeys("ind");
		Thread.sleep(2000);
		List<WebElement> countrylist = driver.findElements(By.cssSelector("li[class='ui-menu-item'] div"));
		for (WebElement countries : countrylist) {
			if (countries.getText().equalsIgnoreCase("India")) {
				countries.click();
				break;
			}
		}

		String value = driver.findElement(By.id("autocomplete")).getAttribute("value");
		System.out.println("Selected Text: " + value);
		
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		String val = "return document.getElementById(\"autocomplete\").value;";
		String text = (String) jse.executeScript(val);
		System.out.println(text);

	}

}
