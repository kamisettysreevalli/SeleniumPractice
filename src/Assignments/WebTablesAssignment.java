package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTablesAssignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		List<WebElement> rowsize = driver.findElements(By.xpath("//table[@class='table-display']//tr"));
		System.out.println(rowsize.size());
		List<WebElement> colsize = driver.findElements(By.xpath("//table[@class='table-display']//th"));
		System.out.println(colsize.size());
		String rowtext = driver.findElement(By.xpath("//table[@class='table-display']//tr[3]")).getText();
		System.out.println(rowtext);

	}

}
