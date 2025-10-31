package com.app.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.app.base.Base;
import com.app.base.BaseClassNew;

public class LoginPagelocators extends BaseClassNew {
	
	public static WebElement getUsername() {
		return driver.findElement(By.id("username"));
	}
	public static WebElement getPassword() {
		return driver.findElement(By.id("password"));
		
	}
	public static WebElement getlogin() {
		  return driver.findElement(By.id("login"));

}
}
