package selenium4Features;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementPartialScreenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		
		d.get("https://rahulshettyacademy.com/angularpractice/");
		String parentwindowID = d.getWindowHandle();
		
		d.switchTo().newWindow(WindowType.WINDOW);
		//d.switchTo().newWindow(WindowType.TAB);
		
		Set<String> allhandles = d.getWindowHandles();
		for(String handle:allhandles)
		{
			if(!handle.equals(parentwindowID))
			{
				d.switchTo().window(handle);
			}
		}
		
		d.get("https://rahulshettyacademy.com/");
		String title = d.findElements(By.cssSelector("div[class='lower-content'] a[href*='https://courses.rahulshettyacademy.com/p']")).get(4).getText();
		d.switchTo().window(parentwindowID);
		WebElement name = d.findElement(By.name("name"));
		name.sendKeys(title);
		
		// partial webelement screenshot 
		File logo = name.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(logo, new File("Logo.png"));
		
		d.quit();

	}

}
