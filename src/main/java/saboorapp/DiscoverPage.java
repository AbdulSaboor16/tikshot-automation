package saboorapp;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;

public class DiscoverPage {

    public static void clickDiscover() throws Exception {

        try {
            WebElement discoverBtn = BaseDriver.driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().className(\"android.widget.ImageView\").instance(14)"
                    )
            );
            discoverBtn.click();
            System.out.println("✔ Discover button clicked!");
        } catch (Exception e) {
            System.out.println("UiSelector failed, trying XPath...");

            BaseDriver.driver.findElement(AppiumBy.xpath(
                    "//android.widget.FrameLayout[@resource-id='android:id/content']" +
                            "/android.widget.FrameLayout/android.widget.FrameLayout" +
                            "/android.view.View/android.view.View/android.view.View/android.view.View" +
                            "/android.widget.ImageView[3]"
            )).click();

            System.out.println("✔ Discover clicked using XPath!");
            Thread.sleep(4000);
        
        }
        
    }
    
}
