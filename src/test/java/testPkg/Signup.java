package testPkg;

import org.testng.annotations.Test;

import com.mostlysane.basepkg.BaseClass;
import com.mostlysane.pagepkg.SignUpPage;

public class Signup extends BaseClass {
	@Test
    public void signupFlowTest() throws InterruptedException {

       SignUpPage sign = new SignUpPage();   // driver from BaseClass
        System.out.println("Signup Page Object Created");

        sign.clickPrfl();
        System.out.println("Clicked on Profile Button");
        Thread.sleep(1000);

        sign.createAcnt();
        System.out.println("Clicked on Create An Account");
        Thread.sleep(1000);

        sign.firstName();
        System.out.println("Entered First Name");

        sign.lastname();
        System.out.println("Entered Last Name");

        sign.email();
        System.out.println("Entered Email");

        sign.mobile();
        System.out.println("Entered Mobile Number");

        sign.password();
        System.out.println("Entered Password");

        sign.otp();
        System.out.println("Entered OTP");

        Thread.sleep(1000);

        System.out.println("Signup Test Completed Successfully");
    }
}