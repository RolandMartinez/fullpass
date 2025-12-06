package hooks;

import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import utils.DriverManager;

public class Hooks {

    @Before(order = 0)
    public void iniciarDriver() {
        DriverManager.crearDriver();
    }

    // Este @After se ejecuta PRIMERO (orden alto) → toma screenshot ANTES de cerrar driver
    @After(order = 1000)
    public void tomarScreenshotSiFalla(Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                byte[] screenshot = DriverManager.getDriver()
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Fallo - " + scenario.getName());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // Este @After se ejecuta DESPUÉS → cierra el driver cuando ya nadie lo necesita
    @After(order = 0)
    public void cerrarDriverAlFinal() {
        DriverManager.cerrarDriver();
    }
}