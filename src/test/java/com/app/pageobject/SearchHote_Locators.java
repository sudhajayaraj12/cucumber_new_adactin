package com.app.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SearchHote_Locators extends LoginPagelocators {
	
	public static WebElement getlocation() {
		return driver.findElement(By.id("location"));
			}
	public static WebElement gethotels() {
		return driver.findElement(By.id("hotels"));
	}
	public static WebElement getroomType() {
		return driver.findElement(By.id("room_type"));
	}
	public static WebElement getnoOfRooms() {
		return driver.findElement(By.id("room_nos"));
	}
	public static WebElement getcheckInDate() {
		return driver.findElement(By.id("datepick_in"));
	}
	public static WebElement getcheckOutDate() {
		return driver.findElement(By.id("datepick_out"));
	}
	public static WebElement getadultRooms() {
		return driver.findElement(By.id("adult_room"));
	}
	public static WebElement getchildRooms() {
		return driver.findElement(By.id("child_room"));
	}
		public static WebElement getsearch() {
		  return driver.findElement(By.id("Submit"));
}
}

