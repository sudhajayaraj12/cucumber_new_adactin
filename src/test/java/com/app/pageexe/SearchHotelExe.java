package com.app.pageexe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.app.base.BaseClassNew;
import com.app.pageobject.SearchHote_Locators;

public class SearchHotelExe extends LoginPageExe {
	public static void location() {
		BaseClassNew.Input(SearchHote_Locators.getlocation(),"Sydney");
	}
	public static void hotels() {
		BaseClassNew.Input(SearchHote_Locators.gethotels(),"Hotel Creek");
	}
	public static void roomType() {
		BaseClassNew.Input(SearchHote_Locators.getroomType(),"1 - One");
	}
	public static void noOfRooms() {
		BaseClassNew.Input(SearchHote_Locators.getnoOfRooms(),"2");
	}
	public static void checkInDate() {
		BaseClassNew.Input(SearchHote_Locators.getcheckInDate(),"08/10/2025");
	}
	public static void checkOutDate() {
		BaseClassNew.Input(SearchHote_Locators.getcheckOutDate(),"09/10/2025");
	}
	public static void adultRooms() {
		BaseClassNew.Input(SearchHote_Locators.getadultRooms(),"2");
	}
	public static void childRooms() {
		BaseClassNew.Input(SearchHote_Locators.getchildRooms(),"2");
	}
	public static void search() {
		BaseClassNew.clickElement(SearchHote_Locators.getsearch());
	}
}
