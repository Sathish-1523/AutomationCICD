package cognizant.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstractcomponents.Abstractcomp;

public class Orderpage extends Abstractcomp {
	WebDriver driver;

	@FindBy(css =".totalRow button")
	WebElement checkoutEle;

	@FindBy(css =".cartSection h3")
	private List<WebElement> cartProducts;
	
	@FindBy(xpath ="//tbody/tr/td[2]")
	private List<WebElement> orderproduct;
	
	public Orderpage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public Boolean VerifyorderDisplay(String productName) {
		Boolean match = orderproduct.stream().anyMatch(product -> product.getText().equalsIgnoreCase(productName));
		return match;

	}
	

}
