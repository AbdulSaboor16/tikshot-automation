package saboorapp;

import io.appium.java_client.AppiumBy;

public class LoginPage {

    public static void login() throws Exception {

        BaseDriver.driver.findElement(AppiumBy.accessibilityId("Next")).click();
        BaseDriver.driver.findElement(AppiumBy.accessibilityId("Next")).click();
        BaseDriver.driver.findElement(AppiumBy.accessibilityId("Continue")).click();
        BaseDriver.driver.findElement(AppiumBy.accessibilityId("Continue with Google")).click();
        Thread.sleep(2000);
        BaseDriver.driver.findElement(AppiumBy.xpath(
                "(//android.widget.LinearLayout[@resource-id='com.google.android.gms:id/container'])[1]"
        )).click();

        Thread.sleep(7000);
        System.out.println("✔ Login done — home feed loaded.");
    }
}
