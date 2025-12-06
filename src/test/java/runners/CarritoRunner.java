package runners;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

    @RunWith(Cucumber.class)
    @CucumberOptions(
            features = "src/test/java/test/features",
            glue = {"stepdefinitions", "hooks"},
            tags = "@CarritoDeCompras",

            plugin = {
                    "pretty",
                    "html:target/cucumber-reports/cucumber-html-report.html",
                    "json:target/cucumber-reports/cucumber.json",
                    "junit:target/cucumber-reports/cucumber.xml"
            }

    )
    public class CarritoRunner {
        // No hace falta nada aquí, JUnit + Cucumber lo ejecuta todo
    }

