package selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {
	
	/*
	 * In Selenium, alerts are small message boxes that notify users or require user interaction, and they can be handled using specific methods provided by the WebDriver.

Types of Alerts in Selenium:

Simple Alert: This type displays a message to the user with an "OK" button. It is used to inform the user about something important.
Confirmation Alert: This alert asks the user to confirm an action, providing options to either accept or dismiss the alert (e.g., "Are you sure you want to delete this?").
Prompt Alert: This alert requests input from the user, allowing them to enter text before accepting or dismissing the alert.

To interact with alerts in Selenium, you can use the following methods from the Alert interface:
accept(): Clicks the "OK" button on the alert.
dismiss(): Clicks the "Cancel" button on the alert.
getText(): Retrieves the text displayed in the alert.
sendKeys(String stringToSend): Sends input to a prompt alert.
	 */

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.name("enter-name")).sendKeys("Sreevalli");
		
		//Simple alert example
		driver.findElement(By.id("alertbtn")).click();
		Thread.sleep(1000);
		Alert simplealert = driver.switchTo().alert();
		String alerttext = simplealert.getText();
		System.out.println(alerttext);
		simplealert.accept();
		
		//Confirmation alert example
		driver.findElement(By.name("enter-name")).sendKeys("Sreevalli");
		driver.findElement(By.id("confirmbtn")).click();
		Thread.sleep(1000);
		Alert confirmationalert = driver.switchTo().alert();
		String confirmalerttext = confirmationalert.getText();
		System.out.println(confirmalerttext);
		confirmationalert.dismiss();
	}

}
