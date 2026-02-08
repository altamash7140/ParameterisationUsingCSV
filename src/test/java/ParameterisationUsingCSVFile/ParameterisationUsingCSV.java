package ParameterisationUsingCSVFile;

import java.io.FileReader;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import au.com.bytecode.opencsv.CSVReader;
import library.Reusability;
import utility.Helper;

public class ParameterisationUsingCSV {
	// Make a variable to store CSV file's path
	String CsvPath = "C:\\Selenium BootCamp 2026\\ParameterisationUsingCSVFile\\CSVFile\\SauceLAbCsvData.csv";
	WebDriver driver;
	
	
	@BeforeTest
	public void setup() throws Exception {
		driver = Helper.startBrowser("GC");
		driver.get("https://www.saucedemo.com/");
		Reusability.capturedScreenShot(driver, "1. Login to sauce labs");	
	}
	
	@Test
	public void locatorsTestingBlog() throws Exception {
		CSVReader Reader = new CSVReader(new FileReader(CsvPath));
		String[] CsvCell;
		while((CsvCell = Reader.readNext()) != null) {
			String Name = CsvCell[3];
			String Password = CsvCell[4];

			
			driver.findElement(By.name("user-name")).sendKeys(Name);
			driver.findElement(By.name("password")).sendKeys(Password);
			driver.findElement(By.xpath("//input[@id='login-button']")).click();
			Reusability.capturedScreenShot(driver, "2. refresh onlt-testing-blog Application");
		}
		Reader.close();
	}
	
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}
	
	
}
