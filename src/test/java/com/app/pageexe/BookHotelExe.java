package com.app.pageexe;

import com.app.base.BaseClassNew;
import com.app.pageobject.BookAHotel_Locators;
import com.app.pageobject.SelectHotel_Locators;

public class BookHotelExe extends SelectHotelExe{
	public static void firstName() {
		BaseClassNew.Input(BookAHotel_Locators.getfirstName(),"sudha");
	}
	public static void lastName() {
		BaseClassNew.Input(BookAHotel_Locators.getlastName(),"jayaraj");
	}
	public static void address() {
		BaseClassNew.Input(BookAHotel_Locators.getaddress(),"no5,gandhinagar pattabiram");
	}
	public static void creditCardNo() {
		BaseClassNew.Input(BookAHotel_Locators.getcreditCardNo(),"1234567891212343");
	}
	public static void creditCardType() {
		BaseClassNew.Input(BookAHotel_Locators.getcreditCardType(),"VISA");
	}
	public static void expiryMonth() {
		BaseClassNew.Input(BookAHotel_Locators.getexpiryMonth(),"January");
	}
	public static void expiryYear() {
		BaseClassNew.Input(BookAHotel_Locators.getexpiryYear(),"2013");
	}
	public static void ccv() {
		BaseClassNew.Input(BookAHotel_Locators.getccv(),"1231");
	}
	public static void bookNow() {
		BaseClassNew.Input(BookAHotel_Locators.getbook_now(),"book_now");
	}
}
