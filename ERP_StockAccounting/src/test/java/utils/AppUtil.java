package utils;

import java.io.FileInputStream;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.pageClasses.AddLogout;
import com.pageClasses.AdminLogin;

public class AppUtil 
{
	public static WebDriver driver;
	public static Properties conpro;
	@BeforeMethod
	public static void setup()throws Throwable
	{
		conpro = new Properties();
		//load property file
		conpro.load(new FileInputStream("./PropertyFiles/Environment.properties"));
		if(conpro.getProperty("Browser").equalsIgnoreCase("Chrome"))
		{
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get(conpro.getProperty("Url"));
			AdminLogin login = PageFactory.initElements(driver, AdminLogin.class);
			login.adminlogin("admin", "master");
		}
		else if(conpro.getProperty("Browser").equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();
			driver.get(conpro.getProperty("Url"));
			AdminLogin login = PageFactory.initElements(driver, AdminLogin.class);
			login.adminlogin("admin", "master");
		}
		else
		{
			try 
			{
				throw new IllegalArgumentException("Browser is not matching");

			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}



	}
	@AfterMethod
	public static void teardown()
	{
		AddLogout logout = PageFactory.initElements(driver, AddLogout.class);
		logout.adminLogout();
		driver.quit();
	}

}
