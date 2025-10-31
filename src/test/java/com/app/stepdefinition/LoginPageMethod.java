package com.app.stepdefinition;

import com.app.base.BaseClassNew;
import com.app.pageobject.BookAHotel_Locators;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginPageMethod extends BookAHotel_Locators{
	
	@Given("Load the browser {string}")
	public void load_the_browser(String string) {
	    BaseClassNew.launchBrowser(string);
	}

	@Given("Load the URL {string}")
	public void load_the_url(String string) {
		BaseClassNew.loadURL(string);
	}
	
	@When("Enter the username  {string}")
	public void enter_the_username(String string) {
		BaseClassNew.Input(getUsername(), string);
	}
	@When("Enter the password  {string}")
	public void enter_the_password(String string) {
		BaseClassNew.Input(getPassword(), string);
	}
	@When("click the login button")
	public void click_the_login_button() {
		BaseClassNew.clickElement(getlogin());
	}
	
	@When("select the location  {string}")
	public void select_the_location(String string) {
		BaseClassNew.dropVisibleText(getlocation(), string);
	}
	@When("select the hotels  {string}")
	public void select_the_hotels(String string) {
		BaseClassNew.dropVisibleText(gethotels(), string);
	}
	@When("select the room type  {string}")
	public void select_the_room_type(String string) {
		BaseClassNew.dropVisibleText(getroomType(), string);
	}
	@When("select the NoofRooms  {string}")
	public void select_the_noof_rooms(String string) {
		BaseClassNew.dropVisibleText(getnoOfRooms(), string);
	}
	@When("select the checkindate  {string}")
	public void select_the_checkindate(String string) {
		BaseClassNew.Input(getcheckInDate(), string);
	}
	@When("select the Checkoutdate  {string}")
	public void select_the_checkoutdate(String string) {
		BaseClassNew.Input(getcheckOutDate(), string);
	}
	@When("select the adultroom  {string}")
	public void select_the_adultroom(String string) {
		BaseClassNew.dropVisibleText(getadultRooms(), string);
	}
	@When("select the Childroom  {string}")
	public void select_the_childroom(String string) {
		BaseClassNew.dropVisibleText(getchildRooms(), string);
	}
	@When("click the search botton")
	public void click_the_search_botton() {
		BaseClassNew.clickElement(getsearch());
	}

	@When("Click the radio button")
	public void click_the_radio_button() {
		BaseClassNew.clickElement(getradioButton());
	}

	@When("click the searchhotel button")
	public void click_the_searchhotel_button() {
		BaseClassNew.clickElement(getcontinee());
	}

//	@Given("booked the  hotel also payment information")
//	public void booked_the_hotel_also_payment_information() {
//		BaseClassNew.
//	}

	@When("Enter the first name  {string}")
	public void enter_the_first_name(String string) {
		BaseClassNew.Input(getfirstName(), string);
	}

	@When("Enter the last name  {string}")
	public void enter_the_last_name(String string) {
		BaseClassNew.Input(getlastName(), string);
	}

	@When("Enter the address  {string}")
	public void enter_the_address(String string) {
		BaseClassNew.Input(getaddress(), string);
	}

	@When("Enter the cc number  {string}")
	public void enter_the_cc_number(String string) {
		BaseClassNew.Input(getcreditCardNo(), string);
	}

	@When("Enter the cc type  {string}")
	public void enter_the_cc_type(String string) {
		BaseClassNew.dropVisibleText(getcreditCardType(), string);
	}

	@When("Enter the expiry month  {string}")
	public void enter_the_expiry_month(String string) {
		BaseClassNew.dropVisibleText(getexpiryMonth(), string);
	}

	@When("Enter the expiry year  {string}")
	public void enter_the_expiry_year(String string) {
		BaseClassNew.dropVisibleText(getexpiryYear(), string);
	}

	@When("Enter ccv number  {string}")
	public void enter_ccv_number(String string) {
		BaseClassNew.Input(getccv(), string);
	}

	@Then("Click the book now button")
	public void click_the_book_now_button() {
		BaseClassNew.clickElement(getbook_now());
	}



}
