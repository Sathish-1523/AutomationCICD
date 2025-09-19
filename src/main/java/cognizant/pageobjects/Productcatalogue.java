package cognizant.pageobjects;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstractcomponents.Abstractcomp;

public class Productcatalogue extends Abstractcomp {
	
	private static final Cartpage Cartpage = null;


	WebDriver driver;
	
	public  Productcatalogue (WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	
	@FindBy(css=".ng-animating")
	WebElement spinner;
	
	@FindBy(xpath="//button[@routerlink='/dashboard/cart']")
	WebElement cartheader;
	 By productsby =By.cssSelector(".mb-3");
	 By Addtocart = By.cssSelector(".card-body button:last-of-type");
	 By Toast = By.cssSelector("#toast-container");
	
	
	public List<WebElement> getproductlist() {
		 WaitforElementToAppear(productsby);
		return products;
	}

	public WebElement Productbyname(String productname) {
		
		WebElement prod = products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productname)).findFirst().orElse(null);
		return prod;
	}
	
	public void AddtoCart(String productname) {
		
	WebElement prod = Productbyname(productname);
		prod.findElement(Addtocart).click();
		WaitforElementToAppear(Toast);
		WaitforElementToDisappear(spinner);
		WaitforWebElementToAppear(cartheader);
		
		
	
	
	
	

	}
	
}
