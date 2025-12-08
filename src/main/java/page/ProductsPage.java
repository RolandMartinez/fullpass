package page;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import utils.DriverManager;

public class ProductsPage {
    private static AndroidDriver driver = DriverManager.getDriver();

    private static By tituloPagina     = By.xpath("//span[text()='Products']");
    private static By botonCarrito     = By.id("shopping_cart_container");

    public static void agregarProductoAlCarrito(String nombreProducto) {
        String xpath = String.format("//div[@id=\"shopping_cart_container\"]/a/span");
        driver.findElement(By.xpath(xpath)).click();
    }

    public static void irAlCarrito() {
        driver.findElement(botonCarrito).click();
    }

    public static boolean estoyEnProductos() {
        return driver.findElements(tituloPagina).size() > 0;
    }
}