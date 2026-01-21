package com.cast.crm.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreatingNewOrganizationPage {
	
  WebDriver driver;
  public CreatingNewOrganizationPage(WebDriver driver) {
	  this.driver=driver;
	  PageFactory.initElements(driver, this);
  }
  @FindBy(name="accountname")
  private WebElement orgNameEdit;
  
  @FindBy(name="ship_street")
  private WebElement shiptextEdit;
  
  @FindBy(name="industry")
  private WebElement industryDD;
  
  @FindBy(xpath ="//input[@title='save [Alt+s]']")
  private WebElement saveBtn;
  
   public WebElement getOrgNameEdit() {
	   return orgNameEdit;
	     }
   public WebElement getShiptextEdit() {
	   return shiptextEdit;
   }
   public WebElement getIndustryDD() {
	   return industryDD;
	}
   public WebElement getUsernameEdit() {
	   return saveBtn;
   }
   public void createorg(String orgName, String text) {
	   orgNameEdit.sendKeys(orgName);
	   shiptextEdit.sendKeys(text);
	   saveBtn.click();
   }
   public void createorg(String orgName, String industries, String text) {
	   orgNameEdit.sendKeys(orgName);
	   shiptextEdit.sendKeys(text);
	   Select sel =new Select(industryDD);
	   sel.selectByVisibleText(industries);
	   saveBtn.click();
    }
   public void createorg(String orgName) {
	   orgNameEdit.sendKeys(orgName);
	   saveBtn.click();

   }
}
