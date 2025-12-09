package testPkg;

import org.testng.annotations.Test;

import com.mostlysane.basepkg.BaseClass;
import com.mostlysane.pagepkg.Cartpage;
import com.mostlysane.pagepkg.Loginclass;
import com.mostlysane.pagepkg.Productpage;

public class cartTest extends BaseClass {
	@Test
	public void VerifyAddToCart() throws InterruptedException {
		Loginclass log=new Loginclass(driver);
		Productpage page=new Productpage(driver);
		Cartpage cart=new Cartpage(driver);
		log.clickLogin();
		log.enterMobileNumber();
		log.enterPassword();
		log.clickSignInWithPassword();
		Thread.sleep(2000);
		page.shopclick();
		page.clickontshirt();
		page.clickonItem();
		page.sizeselection1();
		page.addtoCart1();
		Thread.sleep(2000);
		cart.addtoCart();
		cart.orderclick();
		cart.checkAddress();
		cart.paymentSelection();
		cart.orderConfirmation();
		
		
	}
	

}
