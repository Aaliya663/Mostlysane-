package testPkg;

import org.testng.annotations.Test;

import com.mostlysane.basepkg.BaseClass;
import com.mostlysane.pagepkg.Loginclass;

public class LoginTest extends BaseClass {
	@Test
	public void loginFlowtest() throws InterruptedException {
	 Loginclass log = new Loginclass(driver);   // driver from BaseClass
    

    log.clickLogin();
    System.out.println("Clicked on Profile Button");
    Thread.sleep(1000);

    log.enterMobileNumber();
    System.out.println("Clicked on Create An Account");
    Thread.sleep(1000);

    log.enterPassword();
    System.out.println("Entered Password");
    
    log.clickSignInWithPassword();
    System.out.println("login completed");

    

    Thread.sleep(1000);

    System.out.println("Login Test Completed Successfully");

}
}