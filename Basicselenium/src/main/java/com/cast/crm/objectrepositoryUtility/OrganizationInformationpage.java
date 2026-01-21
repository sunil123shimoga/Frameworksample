package com.cast.crm.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInformationpage {

	 WebDriver driver;
	public  OrganizationInformationpage(WebDriver driver) {
		this.driver =driver;
		PageFactory.initElements(driver, this);

	}
  @FindBy(className="dvHeader Text")
  private WebElement headerMsg;
  
  public WebElement getHeaderMsg() {
	  return headerMsg;
  }
}
  