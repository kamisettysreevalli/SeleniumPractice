package selenium;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SSLcheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeOptions co = new ChromeOptions();
		//Proxy pr = new Proxy();
		//pr.setHttpProxy("myhttpproxy:3337");
		//co.setCapability("proxy", pr);
		co.setAcceptInsecureCerts(true);
		//co.setExperimentalOption("excludeswitches", Arrays.asList("disable-popup-blocking"));
		WebDriver d = new ChromeDriver(co);
		d.manage().window().maximize();
		d.manage().deleteAllCookies();
		Set<Cookie> cookies = d.manage().getCookies();
		Iterator<Cookie> itr = cookies.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
		//d.manage().deleteCookieNamed("sessionKey");
		d.get("https://expired.badssl.com/");
		System.out.println(d.getTitle());
	}

}
