package com.cast.crm.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationsPage {
	WebDriver driver;
	public OrganizationsPage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
		}
    @FindBy(xpath = "//img[contains(@little,'Create Organization...')]")
     private WebElement createNeworgBtn;   
    @FindBy(name="search_field")
    private WebElement searchDD;
       @FindBy(name="search_text")
    private WebElement searchtext;
         public WebElement getsearchDD() {
    	return searchDD;
    	}
    public WebElement getsearchtext() {
    	return searchtext;
  }
    public WebElement getSubmitBtn() {
    	return submitBtn;
    }
    @FindBy(name="submit")
    private WebElement submitBtn;  
    public WebElement getCreateNeworgBtn() {
    	return createNeworgBtn;
    }
}
