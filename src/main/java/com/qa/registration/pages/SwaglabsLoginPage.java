package com.qa.registration.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.registration.constants.AppConstants;
import com.qa.registration.utility.ElementUtill;

public class SwaglabsLoginPage {

	private WebDriver driver;
	private ElementUtill eleUtill;
	private By username = By.id("user-name");
	private By pwd = By.id("password");
	private By LoginButton = By.id("login-button");
	private By backpack=By.xpath("//button[@id=\"add-to-cart-sauce-labs-backpack\"]");
	private By backLight= By.xpath("//button[@id=\"add-to-cart-sauce-labs-bike-light\"]");
	private By Cart=By.xpath("//div[@id=\"shopping_cart_container\"]");
	private By ProductnameValidate_1=By.xpath("//a[@id=\"item_4_title_link\"]");
	private By ProductnameValidate_2=By.xpath("//a[@id=\"item_0_title_link\"]");
	private By NameOfAllProduct=By.xpath("//div[@class=\"inventory_item_name\"]");
//	private By Remove1st=By.xpath("//div[@data-test=\"inventory-item\"]//button[@data-test=\"remove-sauce-labs-backpack\"]");
	private By Remove1st=By.xpath("//button[@id=\"remove-sauce-labs-backpack\"]");
	private By Checkout=By.xpath("//button[@id=\"checkout\"]");
	private By checkout=By.xpath("//button[@id=\"checkout\"]");
	private By CheckoutTitle=By.xpath("//span[@data-test=\"title\"]");
	private By First_name= By.xpath("//input[@id=\"first-name\"]");
	private By last_name= By.xpath("//input[@id=\"last-name\"]");
	private By postal_code= By.xpath("//input[@id=\"postal-code\"]");
	private By Continue_Button=By.xpath("//input[@id=\"continue\"]");
	private By Finish_button=By.xpath("//button[@id=\"finish\"]");
	private By CheckOut_Status=By.xpath("//h2[@data-test='complete-header']");
	private By Checkout_Page_header=By.xpath("//h2[@data-test=\"complete-header\"]");
	private By Complete_text=By.xpath("//div[@data-test=\"complete-text\"]");
	
	public SwaglabsLoginPage(WebDriver driver) {
		this.driver = driver;
		eleUtill = new ElementUtill(driver);
	}
	
	public void loginPage()  {
		eleUtill.doSendKeys(username, "standard_user");
		eleUtill.doSendKeys(pwd, "secret_sauce");
		eleUtill.doClick(LoginButton);
		System.out.println("UserID and Pwd provided");
//		eleUtill.Waitalerts();
//		System.out.println("Alert handled");
	}

	public String getRegPageTitle() {
		String Title = driver.getTitle();
		System.out.println(Title);
		return Title;
	}
	public void AddProductToCart() throws InterruptedException {
		eleUtill.doClick(backpack);
		eleUtill.doClick(backLight);
		Thread.sleep(2000);
		eleUtill.doClick(Cart);
	}
	public String ProductVerify(String ExpectedName) {
//		String First_prooduct=eleUtill.getText(ProductnameValidate_1);
//		String Second_prooduct=eleUtill.getText(ProductnameValidate_2);
//	
		return eleUtill.GetTextAll(NameOfAllProduct, ExpectedName);
	}
	
	public void RemoveProduct(String productName) 
	{
		eleUtill.doClick(Remove1st);
		//CheckOutFlow
		eleUtill.doClick(checkout);
		//CheckOut Form Starts
		//Check Tittle of page
		eleUtill.GetTextAll(CheckoutTitle, "Checkout: Your Information");
		eleUtill.doSendKeys(First_name, "Test");
		eleUtill.doSendKeys(last_name, "Test");
		eleUtill.doSendKeys(postal_code, "1234");
		eleUtill.doClick(Continue_Button);
		eleUtill.doClick(Finish_button);
	}
	public void MessagesValidation(String Expected_CheckoutStatus) {
		eleUtill.GetTextAll(CheckOut_Status, "Expected_Checkout_Status");
		System.out.println(Expected_CheckoutStatus);
//		eleUtill.GetTextAll(Checkout_Page_header,"Checkout_Page_header");
//		eleUtill.doSendKeys(last_name, productName);
	}

}
