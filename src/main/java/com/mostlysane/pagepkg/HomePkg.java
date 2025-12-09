package com.mostlysane.pagepkg;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePkg {
	WebDriver driver;

   

	public HomePkg(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "/html/body/app-root/app-header/div[1]/header/div[1]/a/img")
    WebElement logo;

    
    @FindBy(xpath  = "/html/body/app-root/app-header/div[1]/header/div[2]/div/ul/li[1]/a")
    WebElement shopCategory;

 
    @FindBy(xpath = "/html/body/app-root/app-header/div[1]/header/div[2]/div/ul/li[2]/a")
    WebElement prajaktaKoliCategory;


    @FindBy(xpath = "//*[@id=\"mat-select-value-1\"]/span/mat-select-trigger")
    WebElement countryFlag;

    @FindBy(xpath = "//*[@id=\"mat-select-value-1\"]/span/mat-select-trigger")
    WebElement countryDropdown;

   
    @FindBy(xpath = "/html/body/app-root/app-header/div[1]/header/div[3]/a[1]")
    WebElement searchButton;
    
    @FindBy(xpath="/html/body/app-root/app-header/div[3]/div/div/input")
    WebElement searchitem;
    
    @FindBy(xpath = "//*[@id=\"lnr-user\"]")
    WebElement profileIcon;

    @FindBy(xpath = "/html/body/app-root/app-header/div[1]/header/div[3]/a[3]/svg")
    WebElement cartIcon;

    @FindBy(xpath = "//img[@alt='d71b742a-e0fc-4887-b257-3f7494dc5ec6.jpg']")
    WebElement bannerImage;


    public boolean isLogoVisible() {
        return logo.isDisplayed();
    }

    public void clickLogo() {
        logo.click();
    }

    public void openShopCategory() {
        shopCategory.click();
    }

    public void openPrajaktaKoliCategory() {
        prajaktaKoliCategory.click();
    }

    public void clickCountryFlag() {
        countryFlag.click();
    }

    public boolean isCountryDropdownVisible() {
        return countryDropdown.isDisplayed();
    }

    public void searchProduct(String productName) throws InterruptedException {
    	Thread.sleep(2000);
        searchButton.click();
        searchitem.sendKeys(productName);
        searchitem.sendKeys(Keys.ENTER);
       
    }

    public void clickProfileIcon() {
        profileIcon.click();
    }

    public void clickCartIcon() {
        cartIcon.click();
    }

    public boolean isBannerDisplayed() {
        return bannerImage.isDisplayed();
    }

    public String getHomePageTitle() {
        return driver.getTitle();
    }

	public boolean isLogoDisplayed() {
		// TODO Auto-generated method stub
		return false;
	}
}


