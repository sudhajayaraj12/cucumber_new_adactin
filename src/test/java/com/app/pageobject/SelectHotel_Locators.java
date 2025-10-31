package com.app.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SelectHotel_Locators extends SearchHote_Locators {
	
	
	public static WebElement getradioButton() {
		return driver.findElement(By.id("radiobutton_0"));
		
	}
	public static WebElement getcontinee() {
		return driver.findElement(By.id("continue"));
		
	}
	
}
