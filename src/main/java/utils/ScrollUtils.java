
package utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ScrollUtils {

    private static final WebDriver driver = DriverManager.getDriver();

    /**
     * Scroll hacia abajo X píxeles
     */
    public static void scrollAbajo(int pixeles) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0," + pixeles + ")", "");
    }

    /**
     * Scroll hacia arriba X píxeles (útil para tu caso)
     */
    public static void scrollArriba(int pixeles) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,-" + pixeles + ")", "");
    }

    /**
     * Scroll media pantalla hacia arriba (lo que necesitas)
     */
    public static void scrollMediaPantallaArriba() {
        scrollArriba(600); // 600px ≈ media pantalla en la mayoría de móviles
    }

    /**
     * Scroll hasta que el elemento sea clickeable (EL MÁS IMPORTANTE)
     */
    public static WebElement scrollYClick(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        for (int i = 0; i < 6; i++) {
            try {
                WebElement elemento = wait.until(ExpectedConditions.elementToBeClickable(locator));
                // Lo hace visible en el centro de la pantalla
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", elemento);
                return elemento;
            } catch (Exception e) {
                // Si no lo encuentra, scrollea un poquito hacia arriba o abajo
                if (i % 2 == 0) {
                    scrollArriba(400);
                } else {
                    scrollAbajo(400);
                }
                try {
                    Thread.sleep(600);
                } catch (InterruptedException ignored) {
                }
            }
        }
        throw new NoSuchElementException("No se pudo encontrar ni hacer clickeable: " + locator);
    }
}