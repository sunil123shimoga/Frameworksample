package com.cast.crm.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {

	WebDriver driver;
	public Homepage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
	}
	 @FindBy(linkText="Organizations")
	private WebElement orglnk;	
	 	
	@FindBy(linkText= "Contacts")
	private WebElement contactlnk; 
	@FindBy(linkText= "Sign Out")
	private WebElement compaignlnk;	
	@FindBy(linkText= "More")
	private WebElement morelnk;	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement admining;
	 	@FindBy(linkText="Compaign")
	private WebElement signoutlnk;
	
	 public WebDriver getdriver() {
		 return driver;
	 }
	 	 public WebElement getOrgLnk() {
		 return orglnk;
		 }	 
	 public WebElement getContactlnk() {
		 return contactlnk;
	 }
	 public WebElement getCompaignlnk() {
		 return compaignlnk;
	 }
	 
	 public WebElement getMorelnk() {
		 return morelnk;
	 }
	 	 		 		 //business libraries
		 public void navigateTocompaignlnk() {
			 Actions act = new Actions(driver);
			 act.moveToElement(morelnk).perform();
			 compaignlnk.click();
		 }
		 public void logout() {
			 Actions act = new Actions(driver);
			 act.moveToElement(admining).perform();
			 signoutlnk.click();
		 }
    }

		 
	 
	 
	  
	 
		 
	
	

	