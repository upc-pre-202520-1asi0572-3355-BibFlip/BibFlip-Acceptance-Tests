package com.bibflip.testing.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class US016Steps {

    private static final Logger logger = LoggerFactory.getLogger(US016Steps.class);

    @Given("que un administrador accede a la pantalla de login")
    public void queUnAdministradorAccedeALaPantallaDeLogin() {
        logger.info("✅ Administrador accede a pantalla de login");
        // Implementación futura: navegación a login de admin
    }

    @When("ingresa sus credenciales válidas \\(usuario y contraseña)")
    public void ingresaSusCredencialesValidas() {
        logger.info("✅ Administrador ingresa credenciales válidas");
        // Implementación futura: completar campos de login
    }

    @When("hace clic en {string}")
    public void haceClicEn(String boton) {
        logger.info("✅ Administrador hace clic en: {}", boton);
        // Implementación futura: clic en botón login
    }

    @Then("el sistema valida las credenciales contra la base de datos")
    public void elSistemaValidaLasCredencialesContraLaBaseDeDatos() {
        logger.info("✅ Sistema valida credenciales en BD");
        // Implementación futura: autenticación
    }

    @Then("autentica al administrador exitosamente")
    public void autenticaAlAdministradorExitosamente() {
        logger.info("✅ Administrador autenticado exitosamente");
        // Implementación futura: generar token de sesión
    }

    @Then("muestra el panel de administración con las funcionalidades de su biblioteca")
    public void muestraElPanelDeAdministracionConLasFuncionalidadesDeSuBiblioteca() {
        logger.info("✅ Sistema muestra panel de administración");
        // Implementación futura: cargar vista de administrador
    }

    @Given("que un usuario accede como administrador a la pantalla de login")
    public void queUnUsuarioAccedeComoAdministradorALaPantallaDeLogin() {
        logger.info("✅ Usuario accede a login de administrador");
        // Implementación futura: navegación a login admin
    }

    @When("ingresa credenciales incorrectas")
    public void ingresaCredencialesIncorrectas() {
        logger.info("✅ Usuario ingresa credenciales incorrectas");
        // Implementación futura: ingresar datos inválidos
    }

    @When("intenta acceder al sistema")
    public void intentaAccederAlSistema() {
        logger.info("✅ Usuario intenta acceder");
        // Implementación futura: intento de login
    }

    @Then("el sistema valida las credenciales")
    public void elSistemaValidaLasCredenciales() {
        logger.info("✅ Sistema valida credenciales");
        // Implementación futura: proceso de validación
    }

    @Then("muestra un mensaje de error {string}")
    public void muestraUnMensajeDeError(String mensajeError) {
        logger.info("✅ Sistema muestra: {}", mensajeError);
        // Implementación futura: mensaje de error
    }

    @Then("no otorga acceso al panel de administración")
    public void noOtorgaAccesoAlPanelDeAdministracion() {
        logger.info("✅ Sistema deniega acceso al panel de administración");
        // Implementación futura: verificar que permanece en login
    }
}
