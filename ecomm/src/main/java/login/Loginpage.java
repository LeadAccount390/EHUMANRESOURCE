package login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utils.commonutils;

public class Loginpage {
	WebDriver driver;
	private final By username=By.xpath("//input[@name='txtUserName']");
	private final By userpassword = By.xpath("//*[@id=\"Table_01\"]/tbody/tr[1]/td[2]/table/tbody/tr[3]/td[2]/input");
	private final By signin = By.xpath("//*[@id=\"Table_01\"]/tbody/tr[1]/td[2]/table/tbody/tr[4]/td[1]/input");
	
	public void login()
	{
		commonutils.enterValue(getUsername(), "selenium" ,true);
		commonutils.enterValue(getPassword(), "selenium"	 ,true);
		commonutils.clickElement(getSignin());
		
	}
	public By getUsername()
	{
		return username;
	}
	public By getPassword()
	{
		return userpassword;
	}
	public By getSignin()
	{
		return signin;
	}
}
