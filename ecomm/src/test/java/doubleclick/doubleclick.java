package doubleclick;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class doubleclick {
	void nani()
	{
		WebDriver driver = new FirefoxDriver();
		driver.get("file:///C:/Users/hp/AppData/Local/Microsoft/Windows/INetCache/IE/Q4ZPHCX2/doubleClickMe[1].html");
		String curr = driver.getTitle();
		System.out.println();
		if(curr.equals("")) 
		{
			System.out.println("title page verified successfully");
		}
		else
		{
			System.out.println("Title pge was not verified successfully");
		}
		// create class and action
		WebElement nilk =driver.findElement(By.xpath("/html/body/button"));
		Actions action = new Actions(driver);
		action.doubleClick(nilk).perform();
		String hik = driver.findElement(By.id("field2")).getAttribute("value");
		System.out.println(hik);
		if(hik.equals("Hello World!"))
		{
			System.out.println("verified the page");
		}else
		{
			System.out.println("not verified page");
		}
		
		
		
	}

	public static void main(String[] args) {
		doubleclick s =new doubleclick();
		s.nani();
	}

}
