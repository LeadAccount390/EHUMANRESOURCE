package Utils;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import com.Hrms.utils.TestNGUtility;

public class commonutils {
	public static WebDriver driver;
	static Properties correct;
	
	public static void readproperties()
	{
		try
		{
			FileInputStream sound = new FileInputStream("D:\\software tester classes\\eclipse practice files\\slenium\\pageobjectmodel project structure\\ecomm\\src\\test\\resource\\config.Properties");
			correct = new Properties();
			correct.load(sound);
		}catch(Exception e)
		{
			System.out.println("files not readly");
			
			
		}
	}
	public static void navigateurl()
	{
		try
		{
			String ink = correct.getProperty("browser");
			if(ink.equals("Firefox"))
			{
				driver = new FirefoxDriver();
			}else
			{
				System.out.println("not verifed browser");
			}
			
		}catch(Exception e)
		{
			System.out.println("error");
		}
		driver.get(correct.getProperty("Url"));
	}
	public static WebElement findelement(By by)
	{
		WebElement element = null;
		try
		{
		element = driver.findElement(by);
		}catch(Exception e)
		{
			System.out.println("not findelement");
		}
		return element;
	}
	void clearWholeText(By by)
	{
		try
		{
			driver.findElement(by).clear();
		}catch(Exception e)
		{
			System.out.println("error");
		}
	}
	public static void enterValue(By by,String value,boolean eClear)
	{
		
		
		try
		{
			driver.findElement(by).sendKeys(value);
			
		}catch(Exception e)
		{
			
		}
		
	
	}
	public static void clickElement(By by)
	{
		try
		{
			driver.findElement(by).click();
			
		}catch(Exception e)
		{
			
		}
	}
	public static void mouseHover(By by)
	{
		try
		{
			new Actions(driver).moveToElement(findelement(by)).perform();
			
		}catch(Exception e)
		{
			TestNGUtility.assertFail(e.getMessage());
		}	
	}
	private static Object Actions(WebElement findelement) {
		// TODO Auto-generated method stub
		return null;
	}

}
