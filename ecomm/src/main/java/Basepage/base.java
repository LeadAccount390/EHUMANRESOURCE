package Basepage;

import org.testng.annotations.Test;

import Utils.commonutils;

import org.testng.annotations.BeforeTest;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;

public class base {
	WebDriver driver;
  @Test
  public void f() {
  }
  @BeforeTest
  public void beforeTest() {
	  commonutils.readproperties();
	  commonutils.navigateurl();
  }

  @AfterTest
  public void afterTest() {
  }

}
