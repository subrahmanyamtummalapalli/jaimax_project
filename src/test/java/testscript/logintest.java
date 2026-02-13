package testscript;

import java.io.IOException;
import java.time.Duration;

import org.testng.annotations.Test;

import reusbility.allmethodes;
import reusbility.baseclassup;
import uppageobject.loginobj;



public class logintest extends baseclassup{
	@Test()
	public void logintc001() throws InterruptedException, IOException
	{
		extent.createTest("create");
		allmethodes act=new allmethodes();
		loginobj ln=new loginobj(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		ln.usname(pro.getProperty("email"));
		extent.createTest("subbu");
		extent.setReportUsesManualConfiguration(true);
		
		
		ln.pwd1(pro.getProperty("password"));
	
		ln.btmm();
		Thread.sleep(3000);
		act.takeScreenshot(driver, "loginscr");
		
		
		
		
		
//		obj.usname("delele1328@apklamp.com");
//		obj.pwd1("123456");	
//      obj.screenshot(driver, "C:\\Users\\SPSOFT\\eclipse-workspace\\jaimaxproject\\ScreenShots.png");

}
	
}
