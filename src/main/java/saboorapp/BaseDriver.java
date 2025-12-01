package saboorapp;

import java.io.File;
import java.net.URI;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class BaseDriver {

    public static AndroidDriver driver;
    public static AppiumDriverLocalService service;

    public static void startDriver() throws Exception {

        service = new AppiumServiceBuilder()
                .withAppiumJS(new File("C://Users//vativeApps_dev//AppData//Roaming//npm//node_modules//appium//index.js"))
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                .build();

        service.start();

        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("Pixel 4a (5G)");
        options.setApp("C://Users//vativeApps_dev//eclipse-workspace//Appium//src//test//java//resources//app-release.apk");
        options.autoGrantPermissions();

        driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
    }
}
