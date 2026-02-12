package aeprjpkg;

import testpages.contactpage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class contact {


	contactpage obj3 = new contactpage();

	@Given("Click on contact")
	public void click_on_contact() {
		obj3.method22();
	}

	@Given("Enter the concate details")
	public void enter_the_concate_details() {
		obj3.method23();
	}

	@When("Click on submit")
	public void click_on_submit() {
		obj3.method24();
	}

	@Then("Click ok on aleart message")
	public void click_ok_on_aleart_message() {
		obj3.method25();
	}

	@Then("Click on Home to go back")
	public void click_on_home_to_go_back() {
		obj3.method26();
	}
}
