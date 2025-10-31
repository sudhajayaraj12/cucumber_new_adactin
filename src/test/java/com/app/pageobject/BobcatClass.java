package com.app.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.app.base.BaseClassNew;

public class BobcatClass extends BaseClassNew {
	
	
	public static WebElement getacceptAllCookies() {
		
	return driver.findElement(By.xpath("//button[contains(text(),'Accept All Cookies')]"));	
	}
	
	public static WebElement getEquipment() {
	 return driver.findElement(By.xpath("(//div[contains(text(),'Equipment')])[4]"));
	}
	
	public static WebElement getloaders() {
	return driver.findElement(By.xpath("//ul[@aria-label='Loaders']"));
	//System.out.println(getloaders.getText());
	}
	
//	public static WebElement getloaders() {
//	WebElement miniequi = driver.findElement(By.xpath("//ul[@aria-label='Mini Excavators']"));
//	System.out.println(miniequi.getText());
//	WebElement Fork= driver.findElement(By.xpath("//ul[@aria-label='Forklifts']"));
//	System.out.println(Fork.getText());
//	WebElement Portable = driver.findElement(By.xpath("//ul[@aria-label='Portable Power']"));
//	System.out.println(Portable.getText());
	
}
