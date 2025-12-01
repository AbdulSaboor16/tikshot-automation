package saboorapp;

import org.testng.annotations.Test;

public class AppiumMainTest {

    @Test
    public void runApp() throws Exception {

        // 1️⃣ Start driver
        BaseDriver.startDriver();

        // 2️⃣ Login
        LoginPage.login();

        // 3️⃣ Video swipes
        VideoSwipe.doVideoScroll();

        // 4️⃣ Profile Click
        ProfilePage.clickProfile();
        
        // 5 Message Click
        MessagePage.clickMessage();
        
        // 6 Discover Click 
        DiscoverPage.clickDiscover();
        Thread.sleep(4000);

        System.out.println("🎉 Test completed successfully!");
    }
}
