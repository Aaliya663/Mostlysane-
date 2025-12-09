package com.mostlysane.pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginclass {
	 WebDriver driver;

	    public Loginclass(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(xpath  = "/html/body/app-root/app-header/div[1]/header/div[3]/a[2]")
	    WebElement login;
	    
	    @FindBy(id = "mat-input-0")
	    WebElement mobileNumberField;

	    @FindBy(id = "mat-input-1")
	    WebElement passwordField;

	    @FindBy(xpath = "//*[@id=\"mat-mdc-dialog-0\"]/div/div/app-authentication-popup/div/div[2]/div/form/div[2]/button")
	    WebElement signInPasswordButton;

	    @FindBy(xpath = "//*[@id=\"mat-mdc-dialog-4\"]/div/div/app-authentication-popup/div/div[2]/div/form/div[2]/label/a")
	    WebElement forgotPasswordLink;

	    @FindBy(xpath = "//div[contains(@class,'error') or contains(@class,'Error')]")
	    WebElement errorMessage;

	    public void clickLogin() throws InterruptedException {
	    	Thread.sleep(2000);
	    	login.click();
	    }

	    public void enterMobileNumber() {
	        mobileNumberField.clear();
	        mobileNumberField.sendKeys("8606908107");
	    }


	    public void enterPassword() {
	        passwordField.clear();
	        passwordField.sendKeys("aaliyanajeem31");
	    }

	    public void clickSignInWithPassword() {
	        signInPasswordButton.click();
	    }

	    public void clickForgotPassword() {
	        forgotPasswordLink.click();
	    }

	    public String getErrorMessage() {
	        try {
	            return errorMessage.getText();
	        } catch (Exception e) {
	            return "No error message displayed";
	        }
	    }
	}


