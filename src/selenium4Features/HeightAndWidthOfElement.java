package selenium4Features;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.*;

public class HeightAndWidthOfElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/angularpractice/");

		/*
		 * Relative Locators examples : above, below, toLeftOf, toRightOf
		 */
		
		WebElement nameeditbox = driver.findElement(By.name("name"));
		String label = driver.findElement(with(By.tagName("label")).above(nameeditbox)).getText();
		System.out.println(label);

		WebElement dob = driver.findElement(By.xpath("//label[@for='dateofBirth']"));
		driver.findElement(with(By.tagName("input")).below(dob)).click();

		WebElement icecreamtext = driver.findElement(By.xpath("//label[@for='exampleCheck1']"));
		driver.findElement(with(By.tagName("input")).toLeftOf(icecreamtext)).click();

		WebElement employmentstatus = driver.findElement(By.xpath("//label[@for='inlineRadio1']"));
		String empstatus = driver.findElement(with(By.tagName("label")).toRightOf(employmentstatus)).getText();
		System.out.println(empstatus);
		
		//Height and Width of an WebElement
		System.out.println(nameeditbox.getRect().getDimension().getHeight());
		System.out.println(nameeditbox.getRect().getDimension().getWidth());

	}

}
