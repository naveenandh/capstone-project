package aeprjpkg;

import testpages.hm_pagetest;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class hm_pg {

	hm_pagetest obj = new hm_pagetest();

	@Given("user opens the browser")
	public void user_opens_the_browser() {

		obj.method1();
	}

	@Given("user enter the invalidemail and invalidpassword")
	public void user_enter_the_invalidemail_and_invalidpassword() {
		obj.method2();

	}

	@When("user click on the login button")
	public void user_click_on_the_login_button() {
		obj.method3();
	}

	@Then("user not able to login printing invalid message")
	public void user_not_able_to_login_printing_invalid_message() throws IOException {
		obj.method4();
		obj.captureScreen("captureScreen");
	}

	@Given("Click on Signup \\/ Login button")
	public void click_on_signup_login_button() {
		obj.method5();

	}

	@Given("Verify New User Signup! is visible")
	public void verify_new_user_signup_is_visible() {
		obj.method6();

	}

	@When("Enter name and already registered email address")
	public void enter_name_and_already_registered_email_address() {
		obj.method7();

	}

	@When("Click Signup button")
	public void click_signup_button() {
		obj.method8();
	}

	@Then("Verify error Email Address already exist! is visible")
	public void verify_error_email_address_already_exist_is_visible() {
		obj.method9();

	}

	@Given("user enter the validemail and validpassword")
	public void user_enter_the_validemail_and_validpassword() {
		obj.method10();

	}

	@Then("user should be redirected to the account dashboard")
	public void user_should_be_redirected_to_the_account_dashboard() {

	}

}
