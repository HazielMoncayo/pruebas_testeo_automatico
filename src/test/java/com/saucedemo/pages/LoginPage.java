package com.saucedemo.pages; // Declara el paquete donde vive la clase

import net.serenitybdd.core.pages.PageObject; // Importa la clase base de Serenity para Page Objects
import org.openqa.selenium.By; // Importa utilidad de Selenium para localizar elementos

public class LoginPage extends PageObject { // Define la clase, hereda de PageObject (patrón Page Object)

    public void abrirPagina() { // Método para abrir la página de login
        getDriver().get("https://www.saucedemo.com"); // Navega el navegador a la URL indicada
        esperarSegundos(2); // Espera 2 segundos (pausa fija)
    }

    public void ingresarCredenciales(String usuario, String password) { // Método que ingresa usuario y contraseña
        getDriver().findElement(By.id("user-name")).sendKeys(usuario); // Busca el campo por id y escribe el usuario
        esperarSegundos(1); // Espera 1 segundo
        getDriver().findElement(By.id("password")).sendKeys(password); // Busca el campo por id y escribe la contraseña
        esperarSegundos(1); // Espera 1 segundo
        getDriver().findElement(By.id("login-button")).click(); // Busca el botón por id y hace clic
        esperarSegundos(2); // Espera 2 segundos
    }

    public boolean catalogoVisible() { // Método que valida si se ve el catálogo
        return getDriver().getCurrentUrl().contains("inventory"); // Verifica si la URL actual contiene "inventory"
    }

    public String mensajeDeError() { // Método que obtiene el texto de error
        return getDriver().findElement(By.cssSelector("h3[data-test='error']")).getText(); // Busca el elemento por selector CSS y devuelve su texto
    }

    private void esperarSegundos(int segundos) { // Método privado auxiliar para pausas
        try { // Inicia bloque de manejo de excepción
            Thread.sleep(segundos * 1000L); // Pausa el hilo la cantidad de milisegundos indicada
        } catch (InterruptedException e) { // Captura si la espera es interrumpida
            Thread.currentThread().interrupt(); // Restaura el estado de interrupción del hilo
        }
    }
}