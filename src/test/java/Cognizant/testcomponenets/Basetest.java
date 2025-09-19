package Cognizant.testcomponenets;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import cognizant.pageobjects.Landingpage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Basetest {
	
	public WebDriver driver;
	public Landingpage landingpage;
	public WebDriver initializebrowser() throws IOException {
		
		 if (driver == null) {
	            WebDriverManager.chromedriver().setup();
	            driver = new ChromeDriver();
	            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	            driver.manage().window().maximize();
	        }
	        
	

		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		return driver;
			
	}
	
	@BeforeMethod(alwaysRun=true)
	public Landingpage launchApplication() throws IOException
	{
		
		 driver = initializebrowser();
		  landingpage = new Landingpage(driver);
		landingpage.goTO();
		return landingpage;
	
		
	}
	

public String getscreenshot(String testcasename, WebDriver driver) throws IOException {
	
	TakesScreenshot ts = (TakesScreenshot) driver;
	File source =ts.getScreenshotAs(OutputType.FILE);
	
	File file = new File(System.getProperty("user.dir")+ "//reports" +testcasename+ ".png");
	
	FileUtils.copyFile(source, file);
	return System.getProperty("user.dir")+ "//reports" +testcasename+ ".png";
	
	
	
}

	
	
	@AfterMethod(alwaysRun=true)
	public void teardown() {
		
		driver.close();
		
	}

}
