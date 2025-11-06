package com.bibflip.testing.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class US010Steps {

    private static final Logger logger = LoggerFactory.getLogger(US010Steps.class);

    @Given("que un visitante accede a la plataforma Bib Flip")
    public void queUnVisitanteAccedeALaPlataformaBibFlip() {
        logger.info("Visitante accede a la plataforma Bib Flip");
        // Implementación futura: navegación a plataforma
    }

    @When("hace clic en la opción {string}")
    public void haceClicEnLaOpcion(String opcion) {
        logger.info("Usuario hace clic en: {}", opcion);
        // Implementación futura: clic en elemento
    }

    @When("completa el formulario con nombre de usuario válido y contraseña")
    public void completaElFormularioConNombreDeUsuarioValidoYContrasena() {
        logger.info("Usuario completa formulario de registro con datos válidos");
        // Implementación futura: completar campos del formulario
    }

    @When("acepta los términos y condiciones")
    public void aceptaLosTerminosYCondiciones() {
        logger.info("Usuario acepta términos y condiciones");
        // Implementación futura: marcar checkbox de términos
    }

    @When("hace clic en el botón {string}")
    public void haceClicEnElBoton(String boton) {
        logger.info("Usuario hace clic en botón: {}", boton);
        // Implementación futura: clic en botón específico
    }

    @Then("el sistema valida que el nombre de usuario no esté registrado")
    public void elSistemaValidaQueElNombreDeUsuarioNoEsteRegistrado() {
        logger.info("Sistema valida disponibilidad de nombre de usuario");
        // Implementación futura: validación en BD
    }

    @Then("crea una nueva cuenta de estudiante en la base de datos")
    public void creaUnaNuevaCuentaDeEstudianteEnLaBaseDeDatos() {
        logger.info("Cuenta de estudiante creada en base de datos");
        // Implementación futura: inserción en BD
    }

    @Then("muestra un mensaje de confirmación {string}")
    public void muestraUnMensajeDeConfirmacion(String mensaje) {
        logger.info("Sistema muestra mensaje: {}", mensaje);
        // Implementación futura: verificar mensaje en pantalla
    }

    @Given("que un visitante accede al formulario de registro")
    public void queUnVisitanteAccedeAlFormularioDeRegistro() {
        logger.info("Visitante accede al formulario de registro");
        // Implementación futura: navegación a formulario
    }

    @When("intenta registrarse con un nombre de usuario ya existente en el sistema")
    public void intentaRegistrarseConUnNombreDeUsuarioYaExistenteEnElSistema() {
        logger.info("Usuario intenta registrarse con nombre existente");
        // Implementación futura: ingresar usuario duplicado
    }

    @When("completa los demás campos del formulario")
    public void completaLosDemasCamposDelFormulario() {
        logger.info("Usuario completa campos restantes del formulario");
        // Implementación futura: completar campos adicionales
    }

    @Then("el sistema detecta que el usuario ya existe")
    public void elSistemaDetectaQueElUsuarioYaExiste() {
        logger.info("Sistema detecta usuario duplicado");
        // Implementación futura: consulta en BD
    }

    @Then("muestra un mensaje de error {string}")
    public void muestraUnMensajeDeError(String mensajeError) {
        logger.info("Sistema muestra error: {}", mensajeError);
        // Implementación futura: verificar mensaje de error
    }

    @Then("no crea una nueva cuenta")
    public void noCreaUnaNuevaCuenta() {
        logger.info("Sistema previene creación de cuenta duplicada");
        // Implementación futura: verificar que no se creó registro
    }

    @When("deja campos obligatorios vacíos")
    public void dejaCamposObligatoriosVacios() {
        logger.info("Usuario deja campos obligatorios vacíos");
        // Implementación futura: dejar campos en blanco
    }

    @Then("el sistema muestra el mensaje de error {string}")
    public void elSistemaMuestraElMensajeDeError(String mensajeError) {
        logger.info("Sistema muestra validación: {}", mensajeError);
        // Implementación futura: verificar mensaje de validación
    }
}
