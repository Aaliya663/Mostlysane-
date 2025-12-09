package testPkg;

import org.testng.annotations.Test;

import com.mostlysane.basepkg.BaseClass;
import com.mostlysane.pagepkg.Loginclass;
import com.mostlysane.pagepkg.Productpage;

public class ProductTest extends BaseClass {
	
	@Test
	public void verifyproduct() throws InterruptedException {
		Loginclass log=new Loginclass(driver);
		Productpage page=new Productpage(driver);
		log.clickLogin();
	    log. enterMobileNumber();
	    log.enterPassword();
	    log.clickSignInWithPassword();
	    Thread.sleep(2000);
	    page.shopclick();
	    page.clickontshirt();
	    Thread.sleep(2000);
	   
	    page.clickonItem();
	    Thread.sleep(2000);
	    page.sizeselection1();
	    
	    page.addtoCart1();
		
	}
	
}
