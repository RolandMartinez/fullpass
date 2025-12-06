package utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.io.FileInputStream;
import java.net.URL;
import java.time.Duration;
import java.util.Map;
import java.util.Properties;

public class DriverManager {

    private static final ThreadLocal<AndroidDriver> driver = new ThreadLocal<>();
    private static final Properties props = new Properties();

    public static void crearDriver() {
        try {
            props.load(new FileInputStream("src/test/resources/config.properties"));

            DesiredCapabilities caps = new DesiredCapabilities();

            // === COMUNES ===
            caps.setCapability("platformName", "Android");
            caps.setCapability("appium:automationName", "UiAutomator2");
            caps.setCapability("appium:deviceName", props.getProperty("android.device.name"));
            caps.setCapability("appium:platformVersion", props.getProperty("android.platform.version"));
            caps.setCapability("appium:newCommandTimeout", 3600);
            caps.setCapability("appium:chromedriverExecutable", props.getProperty("android.chromedriver.executable"));

            // === TIEMPOS DE ESPERA (muy recomendado) ===
            caps.setCapability("appium:implicitlyWait", 15);  // segundos

            String target = props.getProperty("test.target", "app").trim().toLowerCase();

            if ("chrome".equals(target)) {
                caps.setCapability("browserName", "Chrome");
                caps.setCapability("appium:chromeOptions", Map.of(
                        "androidPackage", "com.android.chrome"
                ));
            } else {
                caps.setCapability("appium:appPackage", props.getProperty("android.app.package"));
                caps.setCapability("appium:appActivity", props.getProperty("android.app.activity"));
                caps.setCapability("appium:ensureWebviewsHavePages", true);
            }

            AndroidDriver androidDriver = new AndroidDriver(new URL("http://127.0.0.1:4723"), caps);
            androidDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
            driver.set(androidDriver);

        } catch (Exception e) {
            throw new RuntimeException("Error creando driver Appium: " + e.getMessage(), e);
        }
    }

    public static AndroidDriver getDriver() {
        AndroidDriver d = driver.get();
        if (d == null) {
            throw new IllegalStateException("Driver es null! ¿Olvidaste llamar a crearDriver()?");
        }
        return d;
    }

    public static void cerrarDriver() {
        AndroidDriver d = driver.get();
        if (d != null) {
            d.quit();
            driver.remove();
        }
    }

    // Bonus: método útil para leer propiedades desde cualquier step
    public static String getProperty(String key) {
        return props.getProperty(key);
    }
}