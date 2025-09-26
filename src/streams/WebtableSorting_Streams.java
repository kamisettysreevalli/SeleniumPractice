package streams;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class WebtableSorting_Streams {

	public static void main(String[] args) throws InterruptedException {

		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		Thread.sleep(3000);

		/*
		 * click on the column of the items list capture all the items in a list capture
		 * text of all items from the original list 
		 * sort the original list 
		 * compare the sorted list and original list
		 */
		d.findElement(By.xpath("//table[contains(@class,'table-bordered')]//th[1]")).click();
		List<WebElement> elelist = d.findElements(By.xpath("//table[contains(@class,'table-bordered')]//tr//td[1]"));

		List<String> orglist = elelist.stream().map(s -> s.getText()).collect(Collectors.toList());
		List<String> sortedlist = orglist.stream().sorted().collect(Collectors.toList());
		Assert.assertTrue(orglist.equals(sortedlist), "org list name" + orglist + "sorted list name:" + sortedlist);
		System.out.println("org list name" + orglist + "sorted list name:" + sortedlist);

		/*
		 * Scan the veggies name column with get text and print the price of the veggie
		 * below code is Pagination Scenario to get the price of the particular vegetable
		 */
		List<String> pricevalue;
		String vegname = "Cheese";

		do {
			List<WebElement> rows = d.findElements(By.xpath("//table[contains(@class,'table-bordered')]//tr//td[1]"));
			pricevalue = rows.stream().filter(s -> s.getText().contains(vegname)).map(s -> getVeggiePrice(s))
					.collect(Collectors.toList());
			pricevalue.forEach(s -> System.out.println(s));
			if (pricevalue.size() < 1) {
				d.findElement(By.cssSelector("a[aria-label='Next']")).click();
			}
		} while (pricevalue.size() < 1);
	}

	public static String getVeggiePrice(WebElement s) {
		String price = s.findElement(By.xpath("following-sibling::td[1]")).getText();
		String discountedprice = s.findElement(By.xpath("following-sibling::td[2]")).getText();
		return "Original price of vegetable is " + price + " and Discounted price of vegetable is " + discountedprice;
	}
}
