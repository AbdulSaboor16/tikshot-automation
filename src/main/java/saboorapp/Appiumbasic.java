//package saboorapp;
//
//import java.io.File;
//import java.net.MalformedURLException;
//import java.net.URI;
//import java.net.URISyntaxException;
//import java.util.HashMap;
//
//import io.appium.java_client.AppiumBy;
//import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.android.options.UiAutomator2Options;
//import io.appium.java_client.service.local.AppiumDriverLocalService;
//import io.appium.java_client.service.local.AppiumServiceBuilder;
//
//import org.openqa.selenium.WebElement;
//import org.testng.annotations.Test;
//
//public class Appiumbasic {
//
//    @Test
//    public void AppiumTest() throws MalformedURLException, URISyntaxException, InterruptedException {
//
//        AppiumDriverLocalService service = new AppiumServiceBuilder()
//                .withAppiumJS(new File("C://Users//vativeApps_dev//AppData//Roaming//npm//node_modules//appium//index.js"))
//                .withIPAddress("127.0.0.1")
//                .usingPort(4723)
//                .build();
//        service.start();
//
//        UiAutomator2Options options = new UiAutomator2Options();
//        options.setDeviceName("Pixel 4a (5G)");
//        options.setApp("C://Users//vativeApps_dev//eclipse-workspace//Appium//src//test//java//resources//app-release.apk");
//        options.autoGrantPermissions();
//
//        AndroidDriver driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
//
//       
//        driver.findElement(AppiumBy.accessibilityId("Next")).click();
//        driver.findElement(AppiumBy.accessibilityId("Next")).click();
//        driver.findElement(AppiumBy.accessibilityId("Continue")).click();
//        driver.findElement(AppiumBy.accessibilityId("Continue with Google")).click();
//        driver.findElement(AppiumBy.xpath("(//android.widget.LinearLayout[@resource-id='com.google.android.gms:id/container'])[1]")).click();
//
//        Thread.sleep(7000); 
//        
//
//     
//     try {
//         WebElement profileBtn = driver.findElement(
//                 AppiumBy.androidUIAutomator(
//                         "new UiSelector().className(\"android.widget.ImageView\").instance(14)"
//                 )
//         );
//         profileBtn.click();
//         System.out.println("✔ Profile button clicked!");
//     } catch (Exception e) {
//         System.out.println("UiSelector failed, trying XPath...");
//
//         driver.findElement(AppiumBy.xpath(
//                 "//android.widget.FrameLayout[@resource-id='android:id/content']" +
//                         "/android.widget.FrameLayout/android.widget.FrameLayout" +
//                         "/android.view.View/android.view.View/android.view.View/android.view.View" +
//                         "/android.widget.ImageView[6]"
//         )).click();
//
//         System.out.println("✔ Profile clicked using XPath!");
//        
//      
//         Thread.sleep(4000);
//         
//         try {
//
//        	    System.out.println("Trying to click profile icon by UISelector...");
//
//        	    WebElement profileIcon = driver.findElement(
//        	            AppiumBy.androidUIAutomator(
//        	                    "new UiSelector().className(\"android.widget.ImageView\").index(1)"
//        	            )
//        	    );
//
//        	    profileIcon.click();
//        	    System.out.println("✔ Profile icon clicked successfully (UIAutomator).");
//
//        	} catch (Exception et) {
//
//        	    System.out.println("UISelector failed — Trying XPath…");
//
//        	    WebElement profileIconXPath = driver.findElement(
//        	            AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView[1]")
//        	    );
//
//        	    profileIconXPath.click();
//        	    System.out.println("✔ Profile icon clicked successfully (XPath fallback).");
//        	}
//         
//         Thread.sleep(2000);
//         driver.findElement(AppiumBy.className("android.widget.Button")).click();
//         Thread.sleep(2000);
//         driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(1)")).click();
//         Thread.sleep(2000);
//         driver.findElement(AppiumBy.className("android.widget.Button")).click();
//}
//}
//}



//package saboorapp;
//
//import java.io.File;
//import java.net.URI;
//import java.time.Duration;
//import java.util.HashMap;
//
//import io.appium.java_client.AppiumBy;
//import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.android.options.UiAutomator2Options;
//import io.appium.java_client.service.local.AppiumDriverLocalService;
//import io.appium.java_client.service.local.AppiumServiceBuilder;
//
//import org.openqa.selenium.Dimension;
//import org.openqa.selenium.WebElement;
//import org.testng.annotations.Test;
//
//public class Appiumbasic {
//
//    @Test
//    public void AppiumTest() throws Exception {
//
//        AppiumDriverLocalService service = new AppiumServiceBuilder()
//                .withAppiumJS(new File("C://Users//vativeApps_dev//AppData//Roaming//npm//node_modules//appium//index.js"))
//                .withIPAddress("127.0.0.1")
//                .usingPort(4723)
//                .build();
//        service.start();
//
//        UiAutomator2Options options = new UiAutomator2Options();
//        options.setDeviceName("Pixel 4a (5G)");
//        options.setApp("C://Users//vativeApps_dev//eclipse-workspace//Appium//src//test//java//resources//app-release.apk");
//        options.autoGrantPermissions();
//
//        AndroidDriver driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
//
//
//
//        driver.findElement(AppiumBy.accessibilityId("Next")).click();
//        driver.findElement(AppiumBy.accessibilityId("Next")).click();
//        driver.findElement(AppiumBy.accessibilityId("Continue")).click();
//        driver.findElement(AppiumBy.accessibilityId("Continue with Google")).click();
//
//        driver.findElement(AppiumBy.xpath(
//                "(//android.widget.LinearLayout[@resource-id='com.google.android.gms:id/container'])[1]"
//        )).click();
//
//        Thread.sleep(7000);
//        System.out.println("✔ Login done — home feed loaded.");
//
//
//        System.out.println("🔥 Starting video scrolling...");
//
//        for (int i = 1; i <= 3; i++) {
//            System.out.println("➡ NEXT video: " + i);
//            swipeUp(driver);
//            Thread.sleep(2000);
//        }
//
//        for (int i = 1; i <= 3; i++) {
//            System.out.println("⬅ PREVIOUS video: " + i);
//            swipeDown(driver);
//            Thread.sleep(2000);
//        }
//
//////        service.stop();
//        Thread.sleep(5000);
//        
//        try {
//        WebElement profileBtn = driver.findElement(
//                AppiumBy.androidUIAutomator(
//                        "new UiSelector().className(\"android.widget.ImageView\").instance(14)"
//                )
//        );
//        profileBtn.click();
//        System.out.println("✔ Profile button clicked!");
//    } catch (Exception e) {
//        System.out.println("UiSelector failed, trying XPath...");
//
//        driver.findElement(AppiumBy.xpath(
//                "//android.widget.FrameLayout[@resource-id='android:id/content']" +
//                        "/android.widget.FrameLayout/android.widget.FrameLayout" +
//                        "/android.view.View/android.view.View/android.view.View/android.view.View" +
//                        "/android.widget.ImageView[6]"
//        )).click();
//
//        System.out.println("✔ Profile clicked using XPath!");
//       
//Thread.sleep(4000);
//        
//        try {
//        WebElement profileBtn = driver.findElement(
//                AppiumBy.androidUIAutomator(
//                        "new UiSelector().className(\"android.widget.ImageView\").instance(14)"
//                )
//        );
//        profileBtn.click();
//        System.out.println("✔ Profile button clicked!");
//    } catch (Exception es) {
//        System.out.println("UiSelector failed, trying XPath...");
//
//        driver.findElement(AppiumBy.xpath(
//                "//android.widget.FrameLayout[@resource-id='android:id/content']" +
//                        "/android.widget.FrameLayout/android.widget.FrameLayout" +
//                        "/android.view.View/android.view.View/android.view.View/android.view.View" +
//                        "/android.widget.ImageView[6]"
//        )).click();
//
//        System.out.println("✔ Profile clicked using XPath!");
//        Thread.sleep(4000);
//     }
//        
//Thread.sleep(4000);
//        
//        try {
//        WebElement profileBtn = driver.findElement(
//                AppiumBy.androidUIAutomator(
//                        "new UiSelector().className(\"android.widget.ImageView\").instance(12)"
//                )
//        );
//        profileBtn.click();
//        System.out.println("✔ Profile button clicked!");
//    } catch (Exception es) {
//        System.out.println("UiSelector failed, trying XPath...");
//
//        driver.findElement(AppiumBy.xpath(
//                "//android.widget.FrameLayout[@resource-id='android:id/content']" +
//                        "/android.widget.FrameLayout/android.widget.FrameLayout" +
//                        "/android.view.View/android.view.View/android.view.View/android.view.View" +
//                        "/android.widget.ImageView[5]"
//        )).click();
//
//        System.out.println("✔ Profile clicked using XPath!");
//        Thread.sleep(4000);
//     }
//           
//        
//        
//        
//    }
//    }
//   
//
//    
//    public void swipeUp(AndroidDriver driver) {
//        Dimension size = driver.manage().window().getSize();
//        int x = size.width / 2;
//
//        int startY = (int)(size.height * 0.80);
//        int endY   = (int)(size.height * 0.20);
//
//        HashMap<String, Object> params = new HashMap<>();
//        params.put("command", "dragGesture");
//        params.put("startX", x);
//        params.put("startY", startY);
//        params.put("endX", x);
//        params.put("endY", endY);
//        params.put("speed", 6000);
//
//        driver.executeScript("mobile: dragGesture", params);
//    }
//
//    public void swipeDown(AndroidDriver driver) {
//        Dimension size = driver.manage().window().getSize();
//        int x = size.width / 2;
//
//        int startY = (int)(size.height * 0.20);
//        int endY   = (int)(size.height * 0.80);
//
//        HashMap<String, Object> params = new HashMap<>();
//        params.put("command", "dragGesture");
//        params.put("startX", x);
//        params.put("startY", startY);
//        params.put("endX", x);
//        params.put("endY", endY);
//        params.put("speed", 6000);
//
//        driver.executeScript("mobile: dragGesture", params);
//    }
//}
//


