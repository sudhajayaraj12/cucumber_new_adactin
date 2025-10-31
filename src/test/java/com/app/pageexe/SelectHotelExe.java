package com.app.pageexe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.app.base.BaseClassNew;
import com.app.pageobject.SearchHote_Locators;
import com.app.pageobject.SelectHotel_Locators;

public class SelectHotelExe extends SearchHotelExe {
	public static void radiobutton() {
		BaseClassNew.Input(SelectHotel_Locators.getradioButton(), "radiobutton_0");
	}
	public static void continee() {
		BaseClassNew.clickElement(SelectHotel_Locators.getcontinee());
	}
}
