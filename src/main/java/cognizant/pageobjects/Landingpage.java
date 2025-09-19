package cognizant.pageobjects;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstractcomponents.Abstractcomp;

public class Landingpage extends Abstractcomp{
	
	WebDriver driver;
	
	public  Landingpage (WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id="userEmail")
	WebElement username;
	
	@FindBy(id="userPassword")
	WebElement password;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="#toast-container")
	WebElement errorMessage;
	
	public Productcatalogue loginappllication(String email, String Password) throws InterruptedException
	{
		username.sendKeys(email);
		password.sendKeys(Password);
		submit.click();
		Thread.sleep(3000l);
		Productcatalogue productcatalogue =new Productcatalogue(driver);
		return productcatalogue;
		
	}
	public void goTO() {
		
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	public String geterrormessage() {
		WaitforWebElementToAppear(errorMessage);
		return errorMessage.getText();
		
	}
	
	
	
	
}
