package uppageobject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class loginobj {
	public static WebDriver driver;
	@FindBy(xpath = "(//input[@class='w-full pl-10 pr-4 bg-white py-3 border rounded-lg focus:ring-2 focus:ring-teal-500 focus:border-teal-500 outline-none transition-all duration-200 border-gray-300'])[1]")
	public WebElement us;
	@FindBy(xpath = "/html/body/div/div/div[4]/main/div/main/div/div[1]/div[2]/div/div/div/form/div[2]/div/input")
	public WebElement pwd;
	@FindBy(xpath = "/html/body/div/div/div[4]/main/div/main/div/div[1]/div[2]/div/div/div/form/button")
	public WebElement btn;
	@FindBy(xpath = "//*[@id=\"basic-addon1\"]/img")
	public WebElement copy;
	@FindBy(xpath = "/html/body/div[3]/div/div/div[2]/div/ul/li[3]/a/img")
	public WebElement whatsuplink;

	public loginobj(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public void usname(String un1) {
		us.sendKeys(un1);
	}

	public void pwd1(String pwd1) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(pwd));
        pwd.clear();
        pwd.sendKeys(pwd1);
		
	}

	public void btmm() {
		btn.click();
	}

	public void copybtn() {
		copy.click();
	}

	public void whatsuplinbutton() {
		whatsuplink.click();
	}

}
