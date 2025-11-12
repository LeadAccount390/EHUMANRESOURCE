package tests;

import Basepage.base;
import Utils.commonutils;
import login.Loginpage;
import login.pimpage;

public class Testpimpage extends base {
	Loginpage count = new Loginpage();
	public void main()
	{
		count.login();
		commonutils.mouseHover(pimpage.getPim());
		commonutils.clickElement(pimpage.getAddEmployee());
	}

}
