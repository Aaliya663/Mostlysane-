package com.mostlysane.pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SignUpPage {
	WebDriver driver;
	
	@FindBy(xpath = ("//*[@id=\"lnr-user\"]"))
	WebElement profile;
	
	@FindBy(linkText = (" Create An Account "))
	WebElement create;
	
	@FindBy(xpath = ("//*[@id=\"mat-input-2\"]"))
	WebElement frstname;
	
	@FindBy(xpath = ("//*[@id=\"mat-mdc-dialog-0\"]/div/div/app-authentication-popup/div/div[2]/form/div/div[1]/div/div[2]/mat-form-field/div[1]/div[2]/div"))
	WebElement lastname;
	
	@FindBy(xpath = ("//*[@id=\"mat-input-4\"]"))
	WebElement email;
	
	
	
	@FindBy(xpath = ("//*[@id=\"mat-mdc-dialog-0\"]/div/div/app-authentication-popup/div/div[2]/form/div/div[4]/mat-form-field/div[1]/div[2]/div"))
	WebElement mobile;
	
	@FindBy(xpath = ("//*[@id=\"mat-input-6\"]"))
	WebElement password;
	
	@FindBy(xpath = ("//*[@id=\"mat-mdc-dialog-0\"]/div/div/app-authentication-popup/div/div[2]/form/div/button"))
	WebElement otp;
	
	public void clickPrfl() {
		profile.click();
	}
	public void createAcnt() {
		create.click();
	}
	public void firstName() {
		frstname.sendKeys("aaliya");
	}
	public void lastname() {
		lastname.sendKeys("aaliya");
	}
	public void email() {
		email.sendKeys("aaliya21@gmail.com");
	}
	public void mobile() {
		mobile.sendKeys("8606908107");
		
	}
	public void password() {
		password.sendKeys("aaliyasiyad");
	}
	public void otp() {
		otp.sendKeys("986756");
		
		
		
	}
	

}
