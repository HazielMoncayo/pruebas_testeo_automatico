package com.saucedemo; // Declara el paquete raíz del proyecto

import org.junit.platform.suite.api.IncludeEngines; // Importa anotación para incluir motores de ejecución
import org.junit.platform.suite.api.SelectClasspathResource; // Importa anotación para seleccionar carpeta de recursos
import org.junit.platform.suite.api.Suite; // Importa anotación que marca la clase como suite de pruebas

@Suite // Marca la clase como suite ejecutable de JUnit 5
@IncludeEngines("cucumber") // Indica que use el motor de Cucumber para ejecutar
@SelectClasspathResource("features") // Indica que busque los archivos .feature en esa carpeta
public class CucumberTestSuite { // Clase vacía que actúa como punto de entrada de la suite
}