import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class goolgleretrive {
	public static WebDriver driver;
public static void main(String[] args) {
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	driver.get("https://www.muvizu.com/");
	List<WebElement> links=driver.findElements(By.tagName("a"));
	int a=links.size();
	System.out.println(a);
	for(WebElement l:links)
	{
	System.out.println(l.getText());
}
}
}