package aeprjpkg;

import testpages.orderpage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Order {
	
	orderpage obj2 = new orderpage();

	@Given("User is navigated to payment page")
	public void user_is_navigated_to_payment_page() throws InterruptedException {

		obj2.method17();
	}

	@When("User has to fill the card details")
	public void user_has_to_fill_the_card_details() throws InterruptedException {
		obj2.method18();

	}

	@When("User clicks on Pay and then confirm the order")
	public void user_clicks_on_pay_and_then_confirm_the_order() throws InterruptedException {
		obj2.method19();
	}

	@When("The order is placed successfully")
	public void the_order_is_placed_successfully() {
		obj2.method20();
	}

	@Then("Click on continue")
	public void click_on_continue() throws InterruptedException {
		obj2.method21();
	}

}
