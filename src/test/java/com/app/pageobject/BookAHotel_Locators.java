package com.app.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class BookAHotel_Locators extends SelectHotel_Locators {
	
	public static WebElement getfirstName() {
		return driver.findElement(By.id("first_name"));
		
	}
	public static WebElement getlastName() {
		return driver.findElement(By.id("last_name"));
		
	}
	public static WebElement getaddress() {
		return driver.findElement(By.id("address"));
		
	}
	public static WebElement getcreditCardNo() {
		return driver.findElement(By.id("cc_num"));
		
	}
	public static WebElement getcreditCardType() {
		return driver.findElement(By.id("cc_type"));
		
	}
	public static WebElement getexpiryMonth() {
		return driver.findElement(By.id("cc_exp_month"));
		
	}
	public static WebElement getexpiryYear() {
		return driver.findElement(By.id("cc_exp_year"));
		
	}
	public static WebElement getccv() {
		return driver.findElement(By.id("cc_cvv"));
		
	}
	public static WebElement getbook_now() {
		return driver.findElement(By.id("book_now"));
		
	}
	
}
