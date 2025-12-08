package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.Serenity;
import utils.AlertasChrome;
import utils.DriverManager;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class CarritoDeComprasStep {

    @Given("que ingreso a la url de E-commerce")
    public void queIngresoALaUrlDeECommerce() {
        String url = DriverManager.getProperty("android.chrome.start.url");
        DriverManager.getDriver().get(url);


        DriverManager.getDriver()
                .findElement(org.openqa.selenium.By.id("user-name"))
                .isDisplayed();

        System.out.println("Página cargada: " + DriverManager.getDriver().getTitle());
    }


    @When("me autentico con el usuario y contraseña$")
    public void meAutenticoConElUsuarioYContraseña() {


        page.LoginPage.escribirUsuario(DriverManager.getProperty("android.usuario"));
        page.LoginPage.escribirPassword(DriverManager.getProperty("android.password"));

        page.LoginPage.pulsarLogin();
        AlertasChrome.cerrarAlertasDeChrome();


        assertTrue("No llegó a la página de productos", page.ProductsPage.estoyEnProductos());
    }

    @When("agrego los productos Sauce Labs Backpack y Sauce Labs Bolt T-Shirt al carrito")
    public void agregoLosProductosAlCarrito() {

        page.AddProducts.agregarDosProductosAlCarrito();


    }

    @When("voy al carrito de compras")
    public void voyAlCarritoDeCompras() {
        page.ProductsPage.irAlCarrito();

    }

    @Then("verifico que aparecen exactamente {int} productos en el carrito")
    public void verificoQueAparecenExactamenteProductosEnElCarrito(int cantidadEsperada) {
        assertEquals("La cantidad de productos en el carrito no coincide",
                cantidadEsperada, page.CartPage.cantidadDeProductos());

    }
}
