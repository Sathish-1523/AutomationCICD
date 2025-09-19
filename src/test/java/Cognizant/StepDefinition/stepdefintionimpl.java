package Cognizant.StepDefinition;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Cognizant.testcomponenets.Basetest;
import cognizant.pageobjects.Cartpage;
import cognizant.pageobjects.CheckoutPage;
import cognizant.pageobjects.ConfirmationPage;
import cognizant.pageobjects.Landingpage;
import cognizant.pageobjects.Productcatalogue;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepdefintionimpl extends Basetest {
	public Landingpage landingpage;
	public Productcatalogue productCatalogue;
	public Cartpage cartPage;
	public ConfirmationPage confirmationPage;
	
	@Given("i landing on Ecommerce page")
	public void i_landing_on_Ecommerce_page() throws IOException {
		
		landingpage = launchApplication();	
	}

	@Given("^logged in with (.+) and (.+)$")
	public void logged_in_with_username_and_password(String username,String password) throws InterruptedException {
		
		 productCatalogue = landingpage.loginappllication(username,password);
		
	}
	
	@When("i add the product {string} to cart")
	public void i_add_the_product_to_cart(String productname) {
		List<WebElement> products = productCatalogue.getproductlist();
		productCatalogue.AddtoCart(productname);
	}

	
	@When("^checkout (.+) and submit the order$")
	public void checkout_and_submit_the_order(String productname) {
		
		 cartPage = productCatalogue.GotoCartPage();

		Boolean match = cartPage.VerifyProductDisplay(productname);
	
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		 confirmationPage = checkoutPage.submitOrder();
	}
	
	@Then("{string} message is displayed on confirmation page")
	public void message_displayed_confirmationpage(String string) {
		
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	}
	
	
	
	
	
	
	
	
	
	
}
