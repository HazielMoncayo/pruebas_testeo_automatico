Feature: Login en SauceDemo

Scenario: Login exitoso con usuario estandar
Given el usuario está en la página de login de SauceDemo
When ingresa el usuario "standard_user" y la contraseña "secret_sauce"
Then deberia ver el catálogo de productos

Scenario: Login fallido con contraseña incorrecta
Given el usuario está en la página de login de SauceDemo
When ingresa el usuario "standard_user" y la contraseña "wrong_password"
Then deberia ver un mensaje de error de credenciales

Scenario: Login fallido con usuario bloqueado
Given el usuario está en la página de login de SauceDemo
When ingresa el usuario "locked_out_user" y la contraseña "secret_sauce"
Then deberia ver un mensaje de error de usuario bloqueado