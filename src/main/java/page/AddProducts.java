package page;

import org.openqa.selenium.By;
import utils.ScrollUtils;

public class AddProducts {

    private static final By ADD_BACKPACK =
            By.xpath("//button[@name='add-to-cart-sauce-labs-backpack']");

    private static final By ADD_TSHIRT =
            By.xpath("//button[@name='add-to-cart-sauce-labs-bolt-t-shirt']");


    public static void agregarDosProductosAlCarrito() {
        ScrollUtils.scrollYClick(ADD_BACKPACK).click();
        ScrollUtils.scrollYClick(ADD_TSHIRT).click();

        ScrollUtils.scrollArriba(800);
    }
}
