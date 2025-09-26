package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_Frames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/nested_frames");
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@name='frame-top']"))); //parent frame
		driver.switchTo().frame(driver.findElement(By.xpath("//frameset[@name='frameset-middle']//frame[@name='frame-middle']"))); //nested frame
		String midtext = driver.findElement(By.xpath("//div[text()='MIDDLE']")).getText(); //get the text inside the nested frame
		System.out.println(midtext);
	}

}
