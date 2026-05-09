package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class HomePage {

	private ActionDriver actionDriver;

	// Define locator using by class
	private By adminTab = By.xpath("//span[text()='Admin']");
	private By userIDButton = By.className("oxd-userdropdown-name");
	private By logoutButton = By.xpath("//a[text()='Logout']");
	private By oranageHRMlogo = By.xpath("//div[@class='oxd-brand-banner']//img");

	private By pimTab = By.xpath("//span[text()='PIM']");
	private By emplSearch = By
			.xpath("//label[text()='Employee Name']/following::input[@placeholder='Type for hints...'][1]");
	private By searchButton = By.xpath("//button[@type='submit']");
	private By emplFirstAndMiddleName = By.xpath("//div[@class='oxd-table-card']/div/div[3]");
	private By emplLastName = By.xpath("//div[@class='oxd-table-card']/div/div[4]");

	// Initialize the ActionDriver object by passing WebDriver instance
//	public HomePage(WebDriver driver) {
//		this.actionDriver = new ActionDriver(driver);
//
//	}
	public HomePage(WebDriver driver) {
		this.actionDriver = BaseClass.getActionDriver();
	}

	// verify if admin tab visible
	public boolean isAdminTabVisible() {
		return actionDriver.isDisplayed(adminTab);
	}

	public boolean verifyOrangeHRMlogo() {
		return actionDriver.isDisplayed(oranageHRMlogo);
	}

	// Method to Navigate to PIM Tab
	public void clickOnPIMTab() {
		actionDriver.click(pimTab);
	}

	// Employee Search
	public void employeeSearch(String value) {
		actionDriver.enterText(emplSearch, value);
		actionDriver.click(searchButton);
		actionDriver.scrollToElement(emplFirstAndMiddleName);
	}

	// verify employee fist and middle name
	public boolean verifyEmployeeFirstAndMiddleName(String empFirstAndMiddleFromDB) {
		return actionDriver.compareText(emplFirstAndMiddleName, empFirstAndMiddleFromDB);
	}

	// verify employee last name
	public boolean verifyEmployeeLastName(String empLastFromDB) {
			return actionDriver.compareText(emplLastName, empLastFromDB);
		}

	// method to perform logout operation
	public void logOut() {
		actionDriver.click(userIDButton);
		actionDriver.click(logoutButton);

	}

}
