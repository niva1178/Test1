package org.stepdefinition;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.pom.Pojo;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class Fb extends BaseClass {
	
	@Given("To launch chrome browser")
	public void to_launch_chrome_browser() {
		
		browserLaunch();
		maxBrowser();
	    
	}

	@When("To open facebook application")
	public void to_open_facebook_application() {
		
		loadUrl("https://www.facebook.com/");
	    
	}

	@When("To fill the valid username on email textbox")
	public void to_fill_the_valid_username_on_email_textbox() {
		
		Pojo p = new Pojo();
		
		WebElement username = p.getUsername();
		passText(username, "niva@gmail.com");
	    
	}

	@When("To fill the valid password on password textbox")
	public void to_fill_the_valid_password_on_password_textbox() {
		
		Pojo p = new Pojo();
		WebElement password = p.getPassword();
		passText(password, "12345678");
	   
	}

	@When("To click login button")
	public void to_click_login_button() {
		
		Pojo p = new Pojo();
		WebElement login = p.getLogin();
		buttonClick(login);
	   
	}

	@Then("To close the browser")
	public void to_close_the_browser() {
		
		closeTheBrowser();
	   
	}

}
