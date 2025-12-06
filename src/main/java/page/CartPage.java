
package page;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.DriverManager;

import java.util.List;

public class CartPage {
    private AndroidDriver driver = DriverManager.getDriver();

    private By itemsEnCarrito = By.className("cart_item");

    public int cantidadDeProductos() {
        List<WebElement> items = driver.findElements(itemsEnCarrito);
        return items.size();
    }

    public String nombreDelProducto(int indice) {
        return driver.findElements(By.className("inventory_item_name")).get(indice).getText();
    }
}