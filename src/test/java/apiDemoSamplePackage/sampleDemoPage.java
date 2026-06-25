package apiDemoSamplePackage;

import java.net.MalformedURLException;
import java.net.URL;

import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class sampleDemoPage {

    @Test
    public void test() {
        System.out.println("Test method running successfully!");
        System.out.println("Java version: " + System.getProperty("java.version"));
    }

    @Test
    public void sampleTest() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("uiautomator2");
        options.setUdid("RZ8R619ALTJ");
        options.setApp("D:\\SOFTWARES\\ApiDemos-debug.apk");

        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        System.out.println("App launched successfully");
        
        
    }
}