package com.mostlysane.pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cartpage {
	WebDriver driver;
	
	@FindBy(xpath = "/html/body/app-root/app-header/div[1]/header/div[3]/a[4]")
	WebElement cartbtn;
	@FindBy(xpath = "/html/body/app-root/app-cart/div/div/div[2]/div[2]/button")
	WebElement order;
	@FindBy(xpath = "/html/body/app-root/app-address/div/div/app-profile-addresses/div/div[2]/div/div/button")
	WebElement address;
	@FindBy(xpath = "/html/body/app-root/app-payment/div[2]/div/div/div[1]/div[3]/h3")
	WebElement payment;
	@FindBy(xpath = "/html/body/app-root/app-payment/div[2]/div/div/div[2]/div/p[2]/button")
	WebElement cnfrmorder;
	
	public Cartpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}

	public void addtoCart() throws InterruptedException {
		cartbtn.click();
		Thread.sleep(2000);
	}
		public void orderclick() throws InterruptedException {
		order.click();
		
		Thread.sleep(2000);
		}
		
		public void checkAddress() {
		address.click();
		}
		public void paymentSelection() {
		payment.click();
		}
		public void orderConfirmation() {
		cnfrmorder.click();
		}
	}
	

