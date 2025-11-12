package login;

import org.openqa.selenium.By;

public class pimpage {
	
	private final static By pimpage = By.xpath("//*[@id=\"pim\"]/a");
	private final static By addemployee = By.xpath("//*[@id=\"pim\"]/ul/li[2]/a/span");

	public static By getPim()
	{
		return pimpage;
	}
	public static By getAddEmployee()
	{
		return addemployee;
	}
}
