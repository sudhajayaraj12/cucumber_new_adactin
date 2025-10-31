package com.app.bobcatstepdef;

import com.app.base.BaseClassNew;
import com.app.pageexe.BobcatExe;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Bobcat extends BobcatExe {
	
	@Given("Load the browser")
	public void load_the_browser() {
		browserLaunch();
	}
	@Given("Open the url")
	public void open_the_url() {
		Url();
	}
	@When("Accept the Cookies")
	public void accept_the_cookies() {
		alertHandle();
	}
	@When("Click the Equipment")
	public void click_the_equipment() {
		Equipment();
	}
	@When("Get the Loaders")
	public void get_the_loaders() {
		loader();
	}
}
