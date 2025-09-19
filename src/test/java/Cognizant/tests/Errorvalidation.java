package Cognizant.tests;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import Cognizant.testcomponenets.Basetest;
import Cognizant.testcomponenets.retry;
import cognizant.pageobjects.Cartpage;
import cognizant.pageobjects.CheckoutPage;
import cognizant.pageobjects.ConfirmationPage;
import cognizant.pageobjects.Productcatalogue;

public class Errorvalidation extends Basetest{

	

	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException
	{

		String productName = "ZARA COAT 3";
		Productcatalogue productCatalogue = landingpage.loginappllication("sathish15@gmail.com", "Sathish23");
		List<WebElement> products = productCatalogue.getproductlist();
		productCatalogue.AddtoCart(productName);
		Cartpage cartPage = productCatalogue.GotoCartPage();
		Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
		
	

	}


}