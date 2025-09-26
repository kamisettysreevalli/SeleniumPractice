package selenium;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScopeofWebDriverAndOpenLinksinSeparateTabs {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		// get all links on the page
		int linksize = driver.findElements(By.tagName("a")).size();
		System.out.println(linksize);
		
		//Limited webdriver scope to only footer and get the links count on footer section
		WebElement footerdriver = driver.findElement(By.id("gf-BIG"));
		int footerlinksize = footerdriver.findElements(By.tagName("a")).size();
		System.out.println(footerlinksize);
		
		//click on each link in the coloumn and check if the pages are opening in new tab
		WebElement coloumndriver = footerdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		int columnlinkssize = coloumndriver.findElements(By.tagName("a")).size();
		System.out.println(columnlinkssize);
		for(int i=1; i<columnlinkssize;i++)
		{
			String linkname = Keys.chord(Keys.CONTROL,Keys.ENTER);
			coloumndriver.findElements(By.tagName("a")).get(i).sendKeys(linkname);
			Thread.sleep(5000);
		}
		
	
		
		Set<String> allwindows = driver.getWindowHandles();
		Iterator<String> it = allwindows.iterator();
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			String windowtitle = driver.getTitle();
			System.out.println(windowtitle);
		}
	}

}
