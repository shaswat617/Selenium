package LearnSelenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class P4_DiffTypesOfWaits {

    /*
    2 different types of waits :
    1. Static
        Thread.sleep(4000ms); [highly not recommended]

    2. Dynamic
        a. Implicit wait
        b. Explicit wait
        c. Fluent wait
     */

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        /*
        implicit wait
        it is applicable to all the elements on the web page
        it is dynamic wait
        it is an instance method present inside TimeOuts Interface
         */

//        WebElement createNewAcc = driver.findElement(By.xpath("//a[@href='/r.php?entry_point=login']"));
//        createNewAcc.click();
//        WebElement createNewAcc = driver.findElement(By.xpath("//a[@data-testid='open-registration-form-button']"));
//        createNewAcc.click();
//        WebElement createNewAcc = driver.findElement(By.xpath("//a[text()='Create new account']"));
//        createNewAcc.click();

        /*
        By.xpath("(//div[text()='First name']//following-sibling::input)[1]")
        By.xpath("//input[@name='firstname']")
        By.name("firstname")
        By.xpath("//input[@aria-label='First name']")
         */


        /*
        Thread.sleep(30000)
        it is static in nature
        it is fixed
        it will keep on waiting until the time mentioned in ms
        it has to throw InterruptedException which is in java.lang package
        or we can make use of try catch
         */
//        Thread.sleep(30000);
//        try
//        {
//            Thread.sleep(30000);
//        }
//        catch (InterruptedException e)
//        {
//            e.getMessage();
//        }

        By firstName = By.xpath("//input[@name='firstname']");
        WebElement firstNameElement = driver.findElement(firstName);

        //explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName));
        wait.until(ExpectedConditions.presenceOfElementLocated(firstName));


    }


}
