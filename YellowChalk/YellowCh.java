package YellowChalk;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class YellowCh {
	    WebDriver driver = new ChromeDriver();

	    @BeforeTest
	    public void goToYellow() throws InterruptedException {
	        driver.get("https://yellowchalk.com/");
	        driver.manage().window().maximize();
	    }
	        @Test
	        public void testYellow() throws InterruptedException {
	        Thread.sleep(2000);
	        String[] menuItems = {"About", "Services", "Projects", "Blog", "Careers", "Contact"};
	        JavascriptExecutor js = (JavascriptExecutor) driver;

	        for (String item : menuItems) {
	            WebElement element = driver.findElement(By.linkText(item));
	            element.click();
	            Thread.sleep(2000);
	            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	            Thread.sleep(2000);

	            System.out.println("Title: " + driver.getTitle());
	            driver.navigate().back();
	            Thread.sleep(2000);
	        }
	    }
	    
	    @AfterTest
	    public void closeWindow() {
	        driver.quit();
	    }
	}

	

