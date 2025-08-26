package TestNgScreenShotListener;

import net.sourceforge.lept4j.ILeptonica;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;

public class P2BaseClass {
    static WebDriver driver;

    public static void initialization() {
        driver = new ChromeDriver();
        driver.get("https://www.google.com/");
    }

    public static void failed(String testMethodName) throws IOException {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(src, new File("/home/rocky/Desktop/fail_" + testMethodName + ".png"));
    }

    public static void closure() {
        driver.quit();
    }
}
