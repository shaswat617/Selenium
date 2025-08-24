package LearnSelenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class P3_DiffBwSomeFuncs {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        // isDisplayed function

        WebElement wholeTextCreatePage = driver.findElement(By.id("reg_pages_msg"));
//        WebElement createPageLink = driver.findElement(By.xpath("//a[@href='/pages/create/?ref_type=registration_form']"));
//        WebElement createPageLink = driver.findElement(By.xpath("//a[text()='Create a Page']"));
//        WebElement createPageLink = driver.findElement(By.linkText("Create a Page"));
        /*
        isDisplayed is applicable for the below mentioned web elements :
        1. text [the one with input tag]
        2. image
        3. radio button / checkbox / dropdown [not recommended]
        4. links [ link text or partial link text ]
         */

//        if (wholeTextCreatePage.isDisplayed())
//        {
//            System.out.println(wholeTextCreatePage.getText());
//        }
        
        // ==================================================================
        /* 
        isEnabled is applicable wherever there is something enabled
        login button
        greyed out text - it is not enabled
        Greyed out radio button
         */
//        if (loginButton.isEnabled())
//        {
//            loginButton.click();
//        }
        // what kind of web elements are applicable for this function
//        if (wholeTextCreatePage.isEnabled())
//        {
//            System.out.println(wholeTextCreatePage.getText());
//        }

        //==================================================================

        /*
        isSelected - used in case of Selectable items
        or what kind of web elements are applicable for this function

        1. drop down button
        2. radio button
        3. checkbox
        4. multi-select checkbox
         */

        if (wholeTextCreatePage.isSelected())
        {
            System.out.println(wholeTextCreatePage.getText());
        }

        driver.quit();
    }

}
