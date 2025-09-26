package streams;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class WebtableFilter_Streams {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		Thread.sleep(3000);
		
		d.findElement(By.id("search-field")).sendKeys("Banana");
		List<WebElement> veggies = d.findElements(By.xpath("//table[contains(@class,'table-bordered')]//tr//td[1]"));
		List<WebElement> filteredveggie = veggies.stream().filter(veggie->veggie.getText().contains("Banana")).collect(Collectors.toList());
		
		Assert.assertEquals(veggies.size(), filteredveggie.size());
		

	}

}
