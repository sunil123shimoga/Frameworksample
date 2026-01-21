package com.cast.crm.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Contactpage {

	WebDriver driver;

	public Contactpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//img[contains(@title,'Create Contact...')]")
	private WebElement createNewcontactBtn;

	@FindBy(name = "search_field")
	private WebElement searchDD;

	public WebElement getCreateNewcontactBtn() {
		return createNewcontactBtn;
	}

	@FindBy(name = "search_text")
	private WebElement searchtext;

}
