package tests;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.BasePage;
import utils.ConfigReader;
import utils.ExcelUtilities;

public class Logintest extends BasePage{
	  
	    @Test
	    public void test1() throws Exception, InterruptedException {
	    	driver= new ChromeDriver();
         driver.get("file:///C:/Users/allad/OneDrive/Desktop/prem.html");
         driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys("prem");
                
}
}
