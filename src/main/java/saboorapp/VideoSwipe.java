package saboorapp;

import java.util.HashMap;
import org.openqa.selenium.Dimension;

public class VideoSwipe {

    public static void swipeUp() {
        Dimension size = BaseDriver.driver.manage().window().getSize();
        int x = size.width / 2;

        HashMap<String, Object> params = new HashMap<>();
        params.put("startX", x);
        params.put("startY", (int)(size.height * 0.80));
        params.put("endX", x);
        params.put("endY", (int)(size.height * 0.20));
        params.put("speed", 6000);

        BaseDriver.driver.executeScript("mobile: dragGesture", params);
    }

    public static void swipeDown() {
        Dimension size = BaseDriver.driver.manage().window().getSize();
        int x = size.width / 2;

        HashMap<String, Object> params = new HashMap<>();
        params.put("startX", x);
        params.put("startY", (int)(size.height * 0.20));
        params.put("endX", x);
        params.put("endY", (int)(size.height * 0.80));
        params.put("speed", 6000);

        BaseDriver.driver.executeScript("mobile: dragGesture", params);
    }

    public static void doVideoScroll() throws Exception {
        System.out.println("🔥 Starting video scrolling...");

        for (int i = 1; i <= 3; i++) {
            System.out.println("➡ NEXT video: " + i);
            swipeUp();
            Thread.sleep(2000);
        }

        for (int i = 1; i <= 3; i++) {
            System.out.println("⬅ PREVIOUS video: " + i);
            swipeDown();
            Thread.sleep(2000);
        }
    }
}
