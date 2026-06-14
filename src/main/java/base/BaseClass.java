package base;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.logging.FileHandler;

public class BaseClass {

    public static WebDriver driver;
    public Properties prop;
    public static Actions a;
    public static Robot r;

    public static String currentUrl;
    public static String pageTitle;

    public static WebDriver getDriver() {
        return driver;
    }
    public BaseClass() {
        try {
            prop = new Properties();
            FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
            prop.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void launchBrowser() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        System.out.println("Browser Launched Successfully");
    }

    public static void launchUrl(String url) {
        driver.get(url);
    }

    public static String getUrl() {
        currentUrl = driver.getCurrentUrl();
        return currentUrl;
    }

    public static String getTitle() {
        pageTitle = driver.getTitle();
        return pageTitle;
    }

    // Clicks
    public static void click(WebElement ele) {
        ele.click();
    }

    public static void doubleClick(WebElement ele) {
        a = new Actions(driver);
        a.doubleClick(ele).perform();
    }

    public static void rightClick(WebElement ele) {
        a = new Actions(driver);
        a.contextClick(ele).perform();
    }

    public static void toMove(WebElement ele) {
        a = new Actions(driver);
        a.moveToElement(ele);
    }

    public static void fillTextBox(WebElement ele, String text) {
        ele.sendKeys(text);
    }

    public static void clearField(WebElement ele) {
        ele.clear();
    }

//    public static void takeSnap(String filename) {
//        TakesScreenshot ts = (TakesScreenshot) driver;
//        File src = ts.getScreenshotAs(OutputType.FILE);
//        File dst = new File("D:\\Study\\Java-Selenium\\Java_Selenium\\Screenshots" + filename + ".png");
//        FileHandler.copy(src, dst);
//    }
}
