package com.mostlysane.pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Productpage {
	 WebDriver driver;
	 @FindBy(xpath = "/html/body/app-root/app-header/div[1]/header/div[2]/div/ul/li[1]/a")
	 WebElement shop;
	 @FindBy(xpath = "/html/body/app-root/app-header/div[1]/header/div[2]/div/ul/li[1]/ul/li[1]/a")
	 WebElement tshirt;
	 @FindBy(css = "two-l")List<WebElement>products;
	 WebElement items;
	 @FindBy(xpath = "/html/body/app-root/app-products/app-product-search/div/section/div/div[1]/a")
	 WebElement itemclick;
	 @FindBy(xpath = "/html/body/app-root/app-products/app-product-details/div/div/div[2]/div[2]/div[1]/div[1]/div/span[3]")
	 WebElement sizeselect;
	 @FindBy(xpath = "/html/body/app-root/app-products/app-product-details/div/div/div[2]/div[2]/div[3]/button")
	 WebElement cart;
	 
	 
	 public Productpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		 PageFactory.initElements(driver, this);
	}
	 public void shopclick() {
		 shop.click();
	 }
	 public void clickontshirt() {
		 tshirt.click();
	 }
	
	 public void clickonItem() {
		 itemclick.click();
	 }
	 public void sizeselection1() {
		 sizeselect.click();
		 
	 }
	 public void addtoCart1() {
		 cart.click();
	 
}
	
		
	 }

