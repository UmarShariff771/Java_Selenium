package listeners;

import base.BaseClass;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class testListeners implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        // Grab the driver instance from BaseClass
        WebDriver driver = BaseClass.getDriver();

        if (driver != null) {
            // 1. Create a unique timestamp for the file name
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String testName = result.getName();

            // 2. Capture the screenshot
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // 3. Define the destination path: root/screenshots/testName_timestamp.png
            String destPath = System.getProperty("user.dir") + "/screenshots/" + testName + "_" + timestamp + ".png";
            File destFile = new File(destPath);

            try {
                // 4. Save file to the target directory
                FileUtils.copyFile(srcFile, destFile);
                System.out.println("Screenshot captured for failed test: " + destPath);
            } catch (IOException e) {
                System.out.println("Failed to save screenshot: " + e.getMessage());
            }
        }
    }
}