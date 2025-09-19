package Cognizant.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Cognizant.testcomponenets.Basetest;
import cognizant.pageobjects.Cartpage;
import cognizant.pageobjects.CheckoutPage;
import cognizant.pageobjects.ConfirmationPage;
import cognizant.pageobjects.Landingpage;
import cognizant.pageobjects.Orderpage;
import cognizant.pageobjects.Productcatalogue;

public class Standalonetest extends Basetest {

	String productname = "ZARA COAT 3";

	@Test(dataProvider = "getdata", groups = { "Purchase" })

	public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {

		Productcatalogue productCatalogue = landingpage.loginappllication(input.get("email"), input.get("password"));
		List<WebElement> products = productCatalogue.getproductlist();
		productCatalogue.AddtoCart(input.get("product"));
		Cartpage cartPage = productCatalogue.GotoCartPage();

		Boolean match = cartPage.VerifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

	}

	@DataProvider
	public Object[][] getdata() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("email", "sathish15@gmail.com");
		map.put("password", "Sathish23");
		map.put("product", "ZARA COAT 3");

		HashMap<String, String> map1 = new HashMap<String, String>();
		map1.put("email", "dhana123@gamil.com");
		map1.put("password", "Sathish15");
		map1.put("product", "ADIDAS ORIGINAL");
		return new Object[][] { { map }, { map1 } };

	}

}
