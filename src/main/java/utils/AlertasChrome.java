
package utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AlertasChrome {

    private static AndroidDriver driver = DriverManager.getDriver();

    private static final By BOTON_NO_GRACIAS = By.id("com.android.chrome:id/negative_button");
    private static final By BOTON_NEGAR = By.id("com.android.chrome:id/negative_button");
    private static final By BOTON_NO_PERMITIR = By.xpath("//android.widget.Button[@text='No permitir' or @text='Deny']");
    private static final By BOTON_CERRAR_ACTUALIZACION = By.id("com.android.chrome:id/close_button");
    private static final By BOTON_ACEPTAR = By.xpath("//android.widget.Button[@resource-id=\"com.android.chrome:id/positive_button\"]");


    public static void cerrarAlertasDeChrome() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));

        try {

            driver.context("NATIVE_APP");

            // Intenta cerrar todas las variantes posibles
            if (!driver.findElements(BOTON_NO_GRACIAS).isEmpty()) {
                wait.until(ExpectedConditions.elementToBeClickable(BOTON_NO_GRACIAS)).click();
            } else if (!driver.findElements(BOTON_NEGAR).isEmpty()) {
                wait.until(ExpectedConditions.elementToBeClickable(BOTON_NEGAR)).click();
            } else if (!driver.findElements(BOTON_NO_PERMITIR).isEmpty()) {
                wait.until(ExpectedConditions.elementToBeClickable(BOTON_NO_PERMITIR)).click();
            } else if (!driver.findElements(BOTON_CERRAR_ACTUALIZACION).isEmpty()) {
                driver.findElement(BOTON_CERRAR_ACTUALIZACION).click();
            }else if (!driver.findElements(BOTON_ACEPTAR).isEmpty()) {
                driver.findElement(BOTON_ACEPTAR).click();
            }


            driver.context("CHROMIUM");

        } catch (Exception e) {

            driver.context("CHROMIUM");
        }
    }
}