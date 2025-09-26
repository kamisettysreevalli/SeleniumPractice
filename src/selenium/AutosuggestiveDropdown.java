package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutosuggestiveDropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		//Validate if UI elements are disbaled or enabled with attributes
		String style = driver.findElement(By.cssSelector(".picker-second")).getAttribute("style");
		System.out.println(style);
		driver.findElement(By.xpath("//input[@value='RoundTrip']")).click();
		Thread.sleep(2000);
		System.out.println(style);
		if(style.contains("1"))
		{
			System.out.println("It's enabled");
			
		}else
		{
			System.out.println("It's not enabled");
		}
		
		//handling Auto suggestive dropdown
		driver.findElement(By.id("autosuggest")).sendKeys("ind");
		Thread.sleep(3000);
		
		List<WebElement> options = driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
		int cs = options.size();
		System.out.println(cs);
		for(WebElement option:options)
		{
			if(option.getText().equalsIgnoreCase("india"))
			{
				option.click();
				break;
			}
		}
		
	}

}
