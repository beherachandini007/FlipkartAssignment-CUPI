package project;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.io.FileHandler;

public class AutomationTask {

	public static void main(String[] args) throws InterruptedException, IOException {

		// create object for chromeDriver class
		WebDriver driver = new ChromeDriver();

		// maximize the browser
		driver.manage().window().maximize();

		// implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Navigate to URL
		driver.get("https://www.flipkart.com/");

		// closing pop up
		driver.findElement(By.xpath("//span[@role='button']")).click();

		// identify the search bar
		driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']"))
				.sendKeys("Bluetooth Speakers");

		// click on search
		driver.findElement(By.xpath("//button[@type='submit']")).submit();

		// select drop down
		driver.findElement(By.xpath("//div[text()='Brand']")).click();

		// identify the boat
		driver.findElement(By.xpath("//div[text()='boAt']")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

//	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='4★ & above']/..//div[@class='ybaCDx']")));

		// using hard wait as WebDriverWait is working as expected
		Thread.sleep(500);

		driver.findElement(By.xpath("//div[text()='4★ & above']/..//div[@class='ybaCDx']")).click();

		driver.findElement(By.xpath("//div[contains(text(),'Price -- Low to High')]")).click();

		// mandatory hard wait as page takes fixed time to load
		Thread.sleep(500);

		// identify first product
		WebElement firstproduct = driver.findElement(By.xpath("(//div[@class='nZIRY7']/child::div)[1]"));

		wait.until(ExpectedConditions.elementToBeClickable(firstproduct)).click();

		// switch to new tab
		String parentWindow = driver.getWindowHandle();
		Set<String> windows = driver.getWindowHandles();
		for (String window : windows) {
			if (!window.equals(parentWindow)) {
				driver.switchTo().window(window);
			}
		}

		// check available offer
		WebElement offer = driver.findElement(By.xpath("//div[contains(text(),'Apply offers ')]"));

		if (offer.isDisplayed()) {

			List<WebElement> offerlist = driver.findElements(By.xpath("//div[text()='Apply']"));

			int count = 0;

			for (count = 0; count <= offerlist.size(); count++) {

			}

			System.out.println("Number of offers available: " + count);

		}

		WebElement addtocart = driver.findElement(By.xpath("//div[text()='Add to cart']"));

		if (addtocart.isDisplayed()) {

			addtocart.click();
			driver.findElement(By.xpath("//div[text()='Go to cart']")).click();

			// hard wait using because web element is visible then it will wait then take
			Thread.sleep(1000);
			TakesScreenshot ts = (TakesScreenshot) driver;
			File temp = ts.getScreenshotAs(OutputType.FILE);
			File dest = new File("./screenshots/cart_result.png");
			FileHandler.copy(temp, dest);

		} else {

			// implementing nested if in case the product shows not deliverable
			if (driver.findElement(By.xpath("//div[text()='Not deliverable in your location']")).isDisplayed()) {

				System.out.println("unable to add to cart.");

				TakesScreenshot ts = (TakesScreenshot) driver;
				File temp = ts.getScreenshotAs(OutputType.FILE);
				File dest = new File("./screenshots/notdeliverable_result.png");
				FileHandler.copy(temp, dest);

			} else if(driver.findElement(By.xpath("//div[text()='Select location']")).isDisplayed()) {
				
				System.out.println("unable to add to cart.");

				TakesScreenshot ts = (TakesScreenshot) driver;
				File temp = ts.getScreenshotAs(OutputType.FILE);
				File dest = new File("./screenshots/notdeliverable_result.png");
				FileHandler.copy(temp, dest);
				
				
			} else {

				System.out.println("Product unavailable — could not be added to cart.");
				// hard wait using because web element is visible then it will wait then take
				// screenshot
				Thread.sleep(1000);
				TakesScreenshot ts = (TakesScreenshot) driver;
				File temp = ts.getScreenshotAs(OutputType.FILE);
				File dest = new File("./screenshots/result.png");
				FileHandler.copy(temp, dest);
			}

		}
		
		//close browser
		driver.quit();
		
		
	}
}