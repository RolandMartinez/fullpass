package page;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import utils.DriverManager;

public class ProductsPage {
    private AndroidDriver driver = DriverManager.getDriver();

    private By tituloPagina     = By.xpath("//span[text()='Products']");
    private By botonCarrito     = By.id("shopping_cart_container");

    public void agregarProductoAlCarrito(String nombreProducto) {
        String xpath = String.format("//android.widget.TextView[@text='%s']/following-sibling::android.widget.Button", nombreProducto);
        driver.findElement(By.xpath(xpath)).click();
    }

    public void irAlCarrito() {
        driver.findElement(botonCarrito).click();
    }

    public boolean estoyEnProductos() {
        return driver.findElements(tituloPagina).size() > 0;
    }
}