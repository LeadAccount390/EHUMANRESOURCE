package rightclick;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class rightclick {
	void milk()
	{
		WebDriver driver = new FirefoxDriver();
		driver.get("https://www.google.com/");
		WebElement hook = driver.findElement(By.className("MV3Tnb"));
		Actions action =new Actions(driver);
		action.contextClick(hook).perform();
	}
	public static void main(String[] args) {
		rightclick g = new rightclick();
		g.milk();

	}

}
