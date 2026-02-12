package aeprjpkg;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import testpages.addtocartpage;

public class add_to_cart {


	addtocartpage obj1 = new addtocartpage();

	@Given("user clicks on Click here to buy products")
	public void user_clicks_on_click_here_to_buy_products() {

		obj1.method11();

	}

	@When("user is navigated to the products window")
	public void user_is_navigated_to_the_products_window() {

		obj1.method12();

	}

	@When("select a product")
	public void select_a_product() throws InterruptedException {

		obj1.method13();

	}

	@When("user clicks on Add to cart option")
	public void user_clicks_on_add_to_cart_option() throws InterruptedException {

		obj1.method14();
	}

	@Then("product is Added to the cart")
	public void product_is_added_to_the_cart() throws InterruptedException {
		obj1.method15();

	}

	@Then("user navigate to cart and proceed")
	public void user_navigate_to_cart_and_proceed() throws InterruptedException {
		obj1.method16();

	}
}