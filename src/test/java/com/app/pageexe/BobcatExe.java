package com.app.pageexe;

import com.app.base.BaseClassNew;
import com.app.pageobject.BobcatClass;

public class BobcatExe extends BobcatClass {

	public static void browserLaunch() {
		launchBrowser("Chrome");		 
			}
	
	public static void Url() {
		loadURL("https://www.bobcat.com/in/en");
		
	}
	public static void alertHandle() {
		clickElement(getacceptAllCookies());
	}
	public static void Equipment() {
		clickElement(getEquipment());
	}
	public static void loader() {
	System.out.println(getloaders().getText());	
	}
}
