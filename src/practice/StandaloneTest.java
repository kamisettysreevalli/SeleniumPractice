package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandaloneTest {

	public static void main(String[] args) throws InterruptedException {
		
		String productName = "ZARA COAT 3";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client");
		
		driver.findElement(By.id("userEmail")).sendKeys("SreevalliK@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Rahul@1238");
		driver.findElement(By.id("login")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		
		List<WebElement> cartitems = driver.findElements(By.cssSelector(".mb-3"));
		WebElement product = cartitems.stream().filter(productname->productname.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		product.findElement(By.xpath("//div[@class='card-body']//button[2]")).click();
		
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("toast-container"))));
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		Thread.sleep(1000);
		
		//driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		List<WebElement> addeditems = driver.findElements(By.xpath("//div[@class='cartSection']//h3"));
		boolean match = addeditems.stream().anyMatch(addeditem->addeditem.getText().equals(productName));
		Assert.assertTrue(match);
		
		driver.findElement(By.cssSelector(".totalRow button")).click();
		
		driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("ind");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		
		List<WebElement> countrylist = driver.findElements(By.xpath("//button[contains(@class,'ta-item')]//span"));
		for(WebElement country: countrylist)
		{
			//String value = country.getText();
			if(country.getText().equalsIgnoreCase("India"))
			{
				country.click();
				break;
			}
		}
		
		driver.findElement(By.cssSelector(".action__submit")).click();
		String tnqmsg = driver.findElement(By.cssSelector(".hero-primary")).getText();
		System.out.println(tnqmsg);
		Assert.assertTrue(tnqmsg.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		driver.quit();
	}

}
