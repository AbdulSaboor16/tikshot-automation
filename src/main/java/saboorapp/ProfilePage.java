package saboorapp;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;

public class ProfilePage {

    public static void clickProfile() throws Exception {

        try {
            WebElement profileBtn = BaseDriver.driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().className(\"android.widget.ImageView\").instance(14)"
                    )
            );
            profileBtn.click();
            System.out.println("✔ Profile button clicked!");
        } catch (Exception e) {
            System.out.println("UiSelector failed, trying XPath...");

            BaseDriver.driver.findElement(AppiumBy.xpath(
                    "//android.widget.FrameLayout[@resource-id='android:id/content']" +
                            "/android.widget.FrameLayout/android.widget.FrameLayout" +
                            "/android.view.View/android.view.View/android.view.View/android.view.View" +
                            "/android.widget.ImageView[6]"
            )).click();

            System.out.println("✔ Profile clicked using XPath!");
            Thread.sleep(4000);
            
            BaseDriver.driver.findElement(AppiumBy.androidUIAutomator( 
            		"new UiSelector().className(\"android.widget.ImageView\").index(1)")).click();
            Thread.sleep(2000);
            BaseDriver.driver.findElement(AppiumBy.className("android.widget.Button")).click();
            Thread.sleep(2000);
            BaseDriver.driver.findElement(AppiumBy.accessibilityId("Edit Profile")).click();
            Thread.sleep(2000);
            BaseDriver.driver.findElement(AppiumBy.androidUIAutomator( 
            		"new UiSelector().className(\"android.widget.ImageView\").instance(0)")).click();
            
            Thread.sleep(2000);
            BaseDriver.driver.findElement(AppiumBy.accessibilityId("Choose from Library")).click();
            Thread.sleep(2000);
            BaseDriver.driver.findElement(AppiumBy.androidUIAutomator( 
            		"new UiSelector().className(\"android.widget.ImageView\").instance(3)")).click();
            Thread.sleep(2000);
            BaseDriver.driver.findElement(AppiumBy.accessibilityId("Done")).click();
            
            Thread.sleep(2000);
            WebElement bioField = BaseDriver.driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().className(\"android.widget.EditText\").instance(2)"
                    )
            );

            bioField.click();
            bioField.clear();
            bioField.sendKeys("Hello World");
            
//            
            BaseDriver.driver.hideKeyboard();
            Thread.sleep(1500);
            BaseDriver.driver.findElement(AppiumBy.accessibilityId("Update")).click();
//
            Thread.sleep(1500);


            System.out.println("✔ BIO text added successfully!");

            Thread.sleep(1500);
        }
        
    }
    
}
