package LearnSelenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;

public class P2_DifferentLocators {
    public static void main(String[] args) throws InterruptedException {
        /*
        //input[@placeholder = 'Email address or phone number']
         */
        WebDriver driver = new ChromeDriver();
//        WebElement userNameTextBoxByXpath = driver.findElement(By.xpath("//input[@id='email']"));
//        userNameTextBoxByXpath.clear();
//        userNameTextBoxByXpath.sendKeys("sales234");


        //locating by CSS Selector
        /*
        tagname#idValue = input#email
        taganame.classValue = input.inputtext
         */

//        WebElement userNameTextBoxByCssSelector = driver.findElement(By.cssSelector("input#email"));
//        userNameTextBoxByCssSelector.clear();
//        userNameTextBoxByCssSelector.sendKeys("sales234");

//        driver.get("https://demowebshop.tricentis.com/");
//        WebElement registerLink = driver.findElement(By.cssSelector("a.ico-register"));
//        registerLink.click();
//        Thread.sleep(4000);
//        WebElement subscribeButton = driver.findElement(By.cssSelector("input.button-1 newsletter-subscribe-button"));
//        subscribeButton.click();
//        Thread.sleep(4000);

        // locating by name

//        WebElement userNameTextBoxByName = driver.findElement(By.name("email"));
//        userNameTextBoxByName.clear();
//        userNameTextBoxByName.sendKeys("sales234");

        //locating by class

//        WebElement userNameByClass = driver.findElement(By.className("inputtext"));
//        userNameByClass.clear();
//        userNameByClass.sendKeys("sales234");

        // locating by link text
        /*
        applicable only in case of links
        1. anchor tag
        2. href
        3. some link text [ enclosed text]
         */
//        driver.get("https://demowebshop.tricentis.com/");
//        WebElement registerLinkText = driver.findElement(By.linkText("Register"));
//        registerLinkText.click();
//        Thread.sleep(4000);

        //locating by partial link text
//        driver.get("https://demowebshop.tricentis.com/");
//        WebElement registerByPartialLinkText = driver.findElement(By.partialLinkText("ister"));
//        registerByPartialLinkText.click();
//        Thread.sleep(5000);

        //locating by tagname [locate all anchor tags and print them on console]
        driver.get("https://www.facebook.com/");
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        for (int i = 0; i<allLinks.size();i++)
        {
//            System.out.println(allLinks.get(i).getText());
            if (!allLinks.get(i).getText().equals(""))
            {
                System.out.println(allLinks.get(i).getText());
            }
        }
        for (WebElement x: allLinks)
        {
//            System.out.println(x.getText());
            if (!x.getText().equals(""))
            {
                System.out.println(x.getText());
            }
        }

//        List<Integer> listOfIntegerObjects = new ArrayList<>();
//        listOfIntegerObjects.add(2);
//        listOfIntegerObjects.add(3);
//        listOfIntegerObjects.add(4);
//        for (int i = 0; i<listOfIntegerObjects.size();i++)
//        {
//            System.out.println(listOfIntegerObjects.get(i));
//        }
//
//        for (int x:listOfIntegerObjects)
//        {
//            System.out.println(x);
//        }


        driver.quit();

    }
}
