package saboorapp;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;

public class MessagePage {

    public static void clickMessage() throws Exception {

        try {
            WebElement messageBtn = BaseDriver.driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().className(\"android.widget.ImageView\").instance(14)"
                    )
            );
            messageBtn.click();
            System.out.println("✔ Message button clicked!");
        } catch (Exception e) {
            System.out.println("UiSelector failed, trying XPath...");

            BaseDriver.driver.findElement(AppiumBy.xpath(
                    "//android.widget.FrameLayout[@resource-id='android:id/content']" +
                            "/android.widget.FrameLayout/android.widget.FrameLayout" +
                            "/android.view.View/android.view.View/android.view.View/android.view.View" +
                            "/android.widget.ImageView[5]"
            )).click();

            System.out.println("✔ Message clicked using XPath!");
            Thread.sleep(4000);
            
         }
       
         
        Thread.sleep(2000);
        BaseDriver.driver.findElement(AppiumBy.androidUIAutomator(
        		"new UiSelector().className(\"android.widget.ImageView\").instance(12)")).click();
        
        Thread.sleep(2000);
        BaseDriver.driver.findElement(AppiumBy.className("android.widget.Button")).click();

    }
}
