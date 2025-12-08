
package page;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.DriverManager;

import java.util.List;

public class CartPage {
    private static AndroidDriver driver = DriverManager.getDriver();

    private static By itemsEnCarrito = By.className("cart_item");

    public static int cantidadDeProductos() {
        List<WebElement> items = driver.findElements(itemsEnCarrito);
        return items.size();
    }

    public static String nombreDelProducto(int indice) {
        return driver.findElements(By.xpath("//div[@id=\"shopping_cart_container\"]")).get(indice).getText();
    }
}