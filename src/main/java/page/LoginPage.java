// src/test/java/pages/LoginPage.java
package page;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import utils.DriverManager;

public class LoginPage {
    private AndroidDriver driver = DriverManager.getDriver();

    private By campoUsuario = By.id("user-name");
    private By campoPassword = By.id("password");
    private By botonLogin = By.id("login-button");

    public void escribirUsuario(String usuario) {
        driver.findElement(campoUsuario).sendKeys(usuario);
    }

    public void escribirPassword(String password) {
        {
            driver.findElement(campoPassword).sendKeys(password);
        }
    }

        public void pulsarLogin () {
            driver.findElement(botonLogin).click();
        }
    }
