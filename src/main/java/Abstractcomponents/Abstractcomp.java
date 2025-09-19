package Abstractcomponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import cognizant.pageobjects.Cartpage;
import cognizant.pageobjects.Orderpage;

public class Abstractcomp {
WebDriver driver;
	public Abstractcomp(WebDriver driver) {
		
		super();
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//button[@routerlink='/dashboard/cart']")
	WebElement cartheader;
	
	@FindBy(css="[routerlink='/dashboard/myorders']")
     WebElement orderheader;
	
	public void WaitforElementToAppear(By findby)
	{
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(7));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findby));
	}
	
	public void WaitforElementToDisappear(WebElement ele) {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(4));
		wait.until(ExpectedConditions.invisibilityOf(ele));
	}

	
	public void WaitforWebElementToAppear(WebElement findby)
	{
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(6));
		wait.until(ExpectedConditions.visibilityOf(findby));
	}
	
	public Cartpage GotoCartPage() {
		WaitforWebElementToAppear(cartheader);
		cartheader.click();
		Cartpage cartpage = new Cartpage(driver);
		return cartpage;
	}
	
	public Orderpage Gotoorderpage() {
		
		orderheader.click();
		Orderpage orderpage = new Orderpage(driver);
		return orderpage;
	}
	
	
	
}
