package com.pageClasses;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;

public class AddCustomer 
{
	WebDriver driver;
	//constructor for invoking methods
	public AddCustomer (WebDriver driver)
	{
		this.driver=driver;
	}
//define Repository(storing the locators information)
	@FindBy(xpath = "(//a[contains(normalize-space(),'Customers')])[2]")
	WebElement click_customers;
	@FindBy(xpath ="(//span[contains(@data-caption,'Add')])[1]")
	WebElement click_Addicon;
	@FindBy(name = "x_Customer_Number")
	WebElement capture_customernumber;
	@FindBy(name = "x_Customer_Name")
	WebElement enter_customername;
	@FindBy(name = "x_Address")
	WebElement enter_address;
	@FindBy(name = "x_City")
	WebElement enter_city;
	@FindBy(name ="x_Country")
	WebElement enter_country;
	@FindBy(name = "x_Contact_Person")
	WebElement enter_contactperson;
	@FindBy(id ="x_Phone_Number")
	WebElement enter_phonenumber;
	@FindBy(name = "x__Email")
	WebElement enter_email;
	@FindBy(name = "x_Mobile_Number")
	WebElement enter_mobilenumber;
	@FindBy(name = "x_Notes")
	WebElement enter_notes;
	@FindBy(id = "btnAction")
	WebElement click_addbtn;
	@FindBy(xpath = "//button[normalize-space()='OK!']")
	WebElement click_confirmok;
	@FindBy(xpath = "(//button[contains(normalize-space(),'OK')])[6]")
	WebElement click_Alertok;
	WebElement webtable;
	//method for validating customer
	public boolean validate_supplier(String Customername,String Address,String City,String Country,
			String contactPerson,String phonenumber,String Email,String mobilenumber,String Notes) throws Throwable
	{
		Actions ac = new Actions(driver);
		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));
		ac.moveToElement(this.click_customers).click().perform();
		mywait.until(ExpectedConditions.elementToBeClickable(this.click_Addicon));
		ac.moveToElement(this.click_Addicon).click().perform();
		mywait.until(ExpectedConditions.visibilityOf(this.capture_customernumber));
		String Exp_Data = this.capture_customernumber.getAttribute("value");
		this.enter_customername.sendKeys(Customername);
		this.enter_address.sendKeys(Address);
		this.enter_city.sendKeys(City);
		this.enter_country.sendKeys(Country);
		this.enter_contactperson.sendKeys(contactPerson);
		this.enter_phonenumber.sendKeys(phonenumber);
		this.enter_email.sendKeys(Email);
		this.enter_mobilenumber.sendKeys(mobilenumber);
		this.enter_notes.sendKeys(Notes);
		this.click_addbtn.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		this.click_confirmok.click();
		Thread.sleep(2000);
		this.click_Alertok.click();
		Thread.sleep(2000);
		String Act_Data = webtable.getText();
		if(Act_Data.equals(Exp_Data))
		{
			Reporter.log("Add customer is success "+Exp_Data+"-------------------------"+Act_Data);
		}
		else
		{
			Reporter.log("Add customer is Unsuccess "+Exp_Data+"-------------------------"+Act_Data);

		}
		return false;
	}
	
	

}
