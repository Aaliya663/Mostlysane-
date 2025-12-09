package testPkg;

import org.testng.Assert;
import org.testng.annotations.Test;


import com.mostlysane.basepkg.BaseClass;
import com.mostlysane.pagepkg.HomePkg;

public class HomePageTest extends BaseClass{
	@Test
	public void verifyHomePageTitle() throws InterruptedException {
		 HomePkg home = new HomePkg(driver);
		 System.out.println("==== HOME PAGE TEST STARTED ====");

	      
	        System.out.println("STEP: Verifying Logo");
	        Assert.assertTrue(home.isLogoVisible(), "Logo is NOT visible!");
	        System.out.println("PASS: Logo is visible");

	      
	        System.out.println("STEP: Verifying Banner Image");
	        Assert.assertTrue(home.isBannerDisplayed(), "Banner image not visible!");
	        System.out.println("PASS: Banner is visible");

	        System.out.println("STEP: Clicking Shop Category");
	        home.openShopCategory();
	        System.out.println("PASS: Shop category clicked");

	        
	        System.out.println("STEP: Clicking Prajakta Koli Category");
	        home.openPrajaktaKoliCategory();
	        System.out.println("PASS: Prajakta Koli category clicked");

	        
	        System.out.println("STEP: Searching for product 'tshirt'");
	        home.searchProduct("tshirt");
	        System.out.println("PASS: Product searched");

	        
	        System.out.println("STEP: Clicking country flag");
	        home.clickCountryFlag();
	        System.out.println("STEP: Verifying country dropdown");
	        Assert.assertTrue(home.isCountryDropdownVisible(), "Country dropdown not visible!");
	        System.out.println("PASS: Country dropdown visible");

	     
	        System.out.println("STEP: Clicking Profile Icon");
	        home.clickProfileIcon();
	        System.out.println("PASS: Profile clicked");

	        
	        System.out.println("STEP: Clicking Cart Icon");
	        home.clickCartIcon();
	        System.out.println("PASS: Cart clicked");

	        System.out.println("==== HOME PAGE TEST COMPLETED SUCCESSFULLY ====");
	    }
	}

		   