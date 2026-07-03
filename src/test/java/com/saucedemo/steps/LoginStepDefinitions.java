package com.saucedemo.steps; // Declara el paquete de los step definitions

import com.saucedemo.pages.LoginPage; // Importa la clase Page Object de login
import io.cucumber.java.After; // Importa anotación para hooks post-escenario
import io.cucumber.java.en.Given; // Importa anotación Gherkin "Given"
import io.cucumber.java.en.Then; // Importa anotación Gherkin "Then"
import io.cucumber.java.en.When; // Importa anotación Gherkin "When"
import net.serenitybdd.annotations.Steps; // Importa anotación de Serenity para inyectar Page Objects
import net.serenitybdd.core.Serenity; // Importa clase utilitaria de Serenity

import static org.junit.jupiter.api.Assertions.assertTrue; // Importa el método assertTrue de JUnit

public class LoginStepDefinitions { // Define la clase de definiciones de pasos

    @Steps // Anotación que inyecta el Page Object gestionado por Serenity
    LoginPage loginPage; // Declara la instancia de LoginPage

    @After // Anotación que ejecuta el método tras cada escenario
    public void afterScenario() { // Método de limpieza post-escenario
        Serenity.getDriver().quit(); // Cierra el navegador/driver
    }

    @Given("el usuario está en la página de login de SauceDemo") // Vincula el paso Gherkin "Given" con el método
    public void elUsuarioEstaEnLaPaginaDeLogin() { // Método que implementa el paso
        loginPage.abrirPagina(); // Llama al método que abre la página de login
    }

    @When("ingresa el usuario {string} y la contraseña {string}") // Vincula el paso "When" con parámetros
    public void ingresaCredenciales(String usuario, String password) { // Método que recibe usuario y contraseña
        loginPage.ingresarCredenciales(usuario, password); // Llama al método que ingresa las credenciales
    }

    @Then("deberia ver el catálogo de productos") // Vincula el paso "Then"
    public void deberiaVerElCatalogo() { // Método que valida el resultado esperado
        assertTrue(loginPage.catalogoVisible(), "No se redirigió al catálogo"); // Afirma que el catálogo es visible
    }

    @Then("deberia ver un mensaje de error de credenciales") // Vincula paso "Then" para error de credenciales
    public void deberiaVerMensajeDeError() { // Método que valida el mensaje de error
        assertTrue(
                loginPage.mensajeDeError().contains("Username and password do not match"), // Verifica que el texto contenga el mensaje esperado
                "No apareció mensaje de error" // Mensaje si la aserción falla
        );
    }

    @Then("deberia ver un mensaje de error de usuario bloqueado") // Vincula paso "Then" para usuario bloqueado
    public void deberiaVerMensajeDeUsuarioBloqueado() { // Método que valida el mensaje de usuario bloqueado
        assertTrue(
                loginPage.mensajeDeError().contains("Sorry, this user has been locked out"), // Verifica que el texto contenga el mensaje de bloqueo
                "No apareció el mensaje de usuario bloqueado" // Mensaje si la aserción falla
        );
    }
}