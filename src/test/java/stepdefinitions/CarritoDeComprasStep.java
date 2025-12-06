package stepdefinitions;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.DriverManager;
import org.openqa.selenium.By;



public class CarritoDeComprasStep {

    @Given("que ingreso a la url de E-commerce")
    public void queIngresoALaUrlDeECommerce() {
        String url = DriverManager.getProperty("android.chrome.start.url");
        DriverManager.getDriver().get(url);

        // Espera a que cargue el campo de usuario
        DriverManager.getDriver()
                .findElement(org.openqa.selenium.By.id("user-name"))
                .isDisplayed();

        System.out.println("Página cargada: " + DriverManager.getDriver().getTitle());
    }


    @When("me autentico con el usuario {string} y contraseña {string}")
    public void meAutenticoConElUsuarioYContrasena(String arg0, String arg1) {
    }
}
