import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class BasicCommands {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        // Handle radio button by click
        driver.findElement(By.xpath("//label[@for='radio2'] / input")).click();

        // Search and select the suggestion
        driver.findElement(By.id("autocomplete")).sendKeys("Russi");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//ul [contains(@class,'ui-autocomplete')] / li")).isDisplayed();
        driver.findElement(By.xpath("//ul [contains(@class,'ui-autocomplete')] / li")).click();
        Thread.sleep(5000);

        // Dropdown
        WebElement dropdown = driver.findElement(By.id("dropdown-class-example"));
        Select s = new Select(dropdown);
        s.selectByIndex(3);

        // Check box
        WebElement cb1 = driver.findElement(By.id("checkBoxOption1"));
        WebElement cb2 = driver.findElement(By.id("checkBoxOption3"));

        cb1.click();
        cb2.click();

        // Window handle
        String currentUrl = driver.getCurrentUrl();
        WebElement windowsBtn = driver.findElement(By.xpath("//legend [contains(.,'Switch Window')] /following-sibling::button"));
        windowsBtn.click();

        Set<String> allWindows = driver.getWindowHandles();
        List<String> windowlist = new ArrayList<>(allWindows);
        driver.switchTo().window(windowlist.get(1));
        Thread.sleep(5000);
        String windowtitle = driver.getTitle();
        System.out.println(windowtitle);
        String getPageHeader = driver.findElement(By.xpath("//astro-island /following-sibling::h1")).getText();
        System.out.println(getPageHeader);
        driver.close();
        driver.switchTo().window(windowlist.get(0));
        // Browser quit
        driver.quit();
    }
}
