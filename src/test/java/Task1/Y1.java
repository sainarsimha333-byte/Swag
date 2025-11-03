package Task1;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class Y1 {
    WebDriver driver;

    @BeforeSuite
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Test(priority=1)
    public void loginAndAddToCart() throws InterruptedException {
        driver.findElement(By.name("user-name")).sendKeys("error_user");
        driver.findElement(By.name("password")).sendKeys("secret_sauce");
        driver.findElement(By.cssSelector("input[type='submit']")).click();
        Thread.sleep(3000); 

        
        for(WebElement btn : driver.findElements(By.xpath("//button[contains(text(),'Add to cart')]"))) {
            btn.click();
        }

        driver.findElement(By.className("shopping_cart_link")).click();
        Thread.sleep(3000);
    }

    @Test(priority=2)
    public void takeScreenshot() throws IOException {
        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        String path = System.getProperty("user.dir") + "/Screenshots/img1.png";
        new File(System.getProperty("user.dir") + "/Screenshots").mkdirs();
        FileUtils.copyFile(src, new File(path));
    }

    @AfterSuite
    public void close() {
        driver.quit();
    }
}
