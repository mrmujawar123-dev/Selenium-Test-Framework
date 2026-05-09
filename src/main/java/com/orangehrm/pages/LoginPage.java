package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class LoginPage {
	
	private ActionDriver actionDriver;
	
	//Define locator using by class
	
	private By userNameField = By.name("username");
	private By passwordField = By.cssSelector("input[type='password']");
	private By loginButton = By.xpath("//button[text()=' Login ']");
	private By errorMessage = By.xpath("//p[text()='Invalid credentials']");
	
	
	//Initialize the ActionDriver object by passing WebDriver instance 
	/*public LoginPage(WebDriver driver) {
		this.actionDriver = new ActionDriver(driver);
		
	}*/
	
	public LoginPage(WebDriver driver) {
		this.actionDriver = BaseClass.getActionDriver();
	}
	
	
	//Method to perform to login
	public void login(String userName, String password) {
		actionDriver.enterText(userNameField, userName);
		actionDriver.enterText(passwordField, password);
		actionDriver.click(loginButton);
		
		
	}
	
	//Method to check if error message isDisplyed
	public boolean isErrorMessageDisplayed() {
		return actionDriver.isDisplayed(errorMessage);
	}
	
	//method for get error message
	public String getErrorMessageText() {
		return actionDriver.getText(errorMessage);
	}
	
	//method to verify  if error  is correct or not 
	public boolean verifyErrorMessage(String expectedErorr) {
		return actionDriver.compareText(errorMessage, expectedErorr);
	}

}
