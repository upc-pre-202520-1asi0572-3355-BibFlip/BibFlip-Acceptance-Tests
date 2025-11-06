package com.bibflip.testing.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class US012Steps {

    private static final Logger logger = LoggerFactory.getLogger(US012Steps.class);

    @Given("que el administrador ha iniciado sesión en el sistema")
    public void queElAdministradorHaIniciadoSesionEnElSistema() {
        logger.info("Administrador ha iniciado sesión en el sistema");
        // Implementación futura: login de administrador
    }

    @When("accede al panel de administración de su biblioteca")
    public void accedeAlPanelDeAdministracionDeSuBiblioteca() {
        logger.info("Administrador accede al panel de gestión");
        // Implementación futura: navegación a panel admin
    }

    @When("selecciona la opción {string}")
    public void seleccionaLaOpcion(String opcion) {
        logger.info("Administrador selecciona: {}", opcion);
        // Implementación futura: clic en opción específica
    }

    @When("completa el formulario con número de cubículo y capacidad de asientos")
    public void completaElFormularioConNumeroDeCubiculoYCapacidadDeAsientos() {
        logger.info("Administrador completa datos del cubículo");
        // Implementación futura: completar campos del formulario
    }

    @When("confirma la acción")
    public void confirmaLaAccion() {
        logger.info("Administrador confirma la acción");
        // Implementación futura: clic en confirmar/guardar
    }

    @Then("el sistema valida que no exista un cubículo con el mismo número en la sede")
    public void elSistemaValidaQueNoExistaUnCubiculoConElMismoNumeroEnLaSede() {
        logger.info("Sistema valida unicidad del número de cubículo");
        // Implementación futura: validación en BD
    }

    @Then("registra el nuevo cubículo en la base de datos")
    public void registraElNuevoCubiculoEnLaBaseDeDatos() {
        logger.info("Cubículo registrado en base de datos");
        // Implementación futura: inserción en BD
    }

    @Then("muestra un mensaje de confirmación {string}")
    public void muestraUnMensajeDeConfirmacion(String mensaje) {
        logger.info("Sistema muestra: {}", mensaje);
        // Implementación futura: verificar mensaje de éxito
    }

    @Given("que el administrador está en el panel de administración")
    public void queElAdministradorEstaEnElPanelDeAdministracion() {
        logger.info("Administrador está en panel de administración");
        // Implementación futura: ubicación en panel
    }

    @When("intenta agregar un cubículo con un número ya existente en la biblioteca")
    public void intentaAgregarUnCubiculoConUnNumeroYaExistenteEnLaBiblioteca() {
        logger.info("Administrador intenta agregar cubículo duplicado");
        // Implementación futura: ingresar número existente
    }

    @Then("el sistema detecta la duplicidad")
    public void elSistemaDetectaLaDuplicidad() {
        logger.info("Sistema detecta cubículo duplicado");
        // Implementación futura: validación de duplicidad
    }

    @Then("muestra un mensaje de error {string}")
    public void muestraUnMensajeDeError(String mensajeError) {
        logger.info("Sistema muestra: {}", mensajeError);
        // Implementación futura: verificar mensaje de error
    }

    @Then("no registra el cubículo duplicado")
    public void noRegistraElCubiculoDuplicado() {
        logger.info("Sistema previene registro duplicado");
        // Implementación futura: verificar que no se creó
    }

    @Given("que el administrador está en el formulario de agregar cubículo")
    public void queElAdministradorEstaEnElFormularioDeAgregarCubiculo() {
        logger.info("Administrador está en formulario de agregar cubículo");
        // Implementación futura: acceso a formulario
    }

    @When("deja campos obligatorios vacíos")
    public void dejaCamposObligatoriosVacios() {
        logger.info("Administrador deja campos obligatorios vacíos");
        // Implementación futura: campos en blanco
    }

    @When("intenta confirmar la acción")
    public void intentaConfirmarLaAccion() {
        logger.info("Administrador intenta confirmar");
        // Implementación futura: clic en confirmar
    }

    @Then("el sistema muestra el mensaje de error {string}")
    public void elSistemaMuestraElMensajeDeError(String mensajeError) {
        logger.info("Sistema muestra validación: {}", mensajeError);
        // Implementación futura: verificar mensaje de validación
    }
}
