package login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PositiveLoginTest {

    //Test case 1: Positive LogIn test
    @Test
    private void positiveLoginTest() throws InterruptedException {
        //Open page
        WebDriver driver =new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        WebElement username=driver.findElement(By.id("username"));
        WebElement password=driver.findElement(By.id("password"));
        WebElement submit=driver.findElement(By.id("submit"));
        submit.isDisplayed();
        //Type username student into Username field
        username.sendKeys("student");
        //Type password Password123 into Password field
        password.sendKeys("Password123");
        //Push Submit button
        submit.click();
        //Verify new page URL contains practicetestautomation.com/logged-in-successfully/
        String url= driver.getCurrentUrl();
        String expectedUrl = "https://practicetestautomation.com/logged-in-successfully/";
        Assert.assertEquals(expectedUrl, url);
        //Verify new page contains expected text ('Congratulations' or 'successfully logged in')
        String pageText = driver.getPageSource();
        String expectedText = "Congratulations student. You successfully logged in!";
        Assert.assertTrue(pageText.contains(expectedText));
        //Verify button Log out is displayed on the new page
        Assert.assertTrue(driver.findElement(By.cssSelector("a.wp-block-button__link")).isDisplayed());
    }
}
