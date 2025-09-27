package com.pageClasses;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddLogout 
{
	@FindBy(xpath = "(//a[normalize-space()='Logout'])[3]")
	WebElement objlogout;
	public void adminLogout()
	{
		objlogout.click();
	}

}
