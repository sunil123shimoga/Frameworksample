package com.cast.crm.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class Loginpage extends WebDriverUtility {
		WebDriver driver;
	public Loginpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
			}
	  //object creation
		@FindBy(name="user_name")
		private	WebElement usernameEdit;
		@FindBy(name="user_password")
	    private WebElement passwordEdit;
		@FindBy(id="submitButton")
		private	WebElement loginBtn;
				//object encapsulation. rule 4
				public WebElement getUsernameEdit() {
					return usernameEdit;
				}
				public WebElement getPasswordEdit() {
					return passwordEdit;
				}
				public WebElement getLoginBtn() {
					return loginBtn;
				}
							//provide action
				public void loginToapp(String Url,String username, String password) {
			waitForpagetoLoad(driver);
			
			driver.manage().window().maximize();
			driver.get(Url);
			usernameEdit.sendKeys(username);
			passwordEdit.sendKeys(password);
			loginBtn.click();
		}
			
			
		}


		
		


