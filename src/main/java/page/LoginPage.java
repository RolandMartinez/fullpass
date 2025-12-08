package page;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import utils.DriverManager;

public class LoginPage {
    private static AndroidDriver driver = DriverManager.getDriver();

    private static By campoUsuario = By.id("user-name");
    private static By campoPassword = By.id("password");
    private static By botonLogin = By.id("login-button");
    private static By aceptarAlerta = By.id("com.android.chrome:id/positive_button");

    public static void escribirUsuario(String usuario) {
        driver.findElement(campoUsuario).sendKeys(usuario);
    }

    public static void escribirPassword(String password) {
        {
            driver.findElement(campoPassword).sendKeys(password);
        }
    }

    public static void pulsarLogin() {
        driver.findElement(botonLogin).click();
    }

    public static void aceptarAlerta() {
        driver.findElement(aceptarAlerta).click();
    }
}
