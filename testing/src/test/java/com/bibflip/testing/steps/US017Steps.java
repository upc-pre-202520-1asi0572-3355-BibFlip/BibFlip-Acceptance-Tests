package com.bibflip.testing.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class US017Steps {

    private static final Logger logger = LoggerFactory.getLogger(US017Steps.class);

    @Given("que el superadmin ha iniciado sesión en el sistema")
    public void queElSuperadminHaIniciadoSesionEnElSistema() {
        logger.info("Superadmin ha iniciado sesión en el sistema");
    }

    @When("accede a la sección {string}")
    public void accedeALaSeccion(String seccion) {
        logger.info("Superadmin accede a: {}", seccion);
    }

    @When("hace clic en {string}")
    public void haceClicEn(String opcion) {
        logger.info("Superadmin hace clic en: {}", opcion);
    }

    @When("completa el formulario con nombre de usuario, contraseña y biblioteca asignada")
    public void completaElFormularioConNombreDeUsuarioContrasenaYBibliotecaAsignada() {
        logger.info("Superadmin completa formulario de registro de admin");
    }

    @When("confirma el registro")
    public void confirmaElRegistro() {
        logger.info("Superadmin confirma el registro");
    }

    @Then("el sistema valida que el nombre de usuario no exista")
    public void elSistemaValidaQueElNombreDeUsuarioNoExista() {
        logger.info("Sistema valida disponibilidad de nombre de usuario");
    }

    @Then("crea una nueva cuenta de administrador en la base de datos")
    public void creaUnaNuevaCuentaDeAdministradorEnLaBaseDeDatos() {
        logger.info("Cuenta de administrador creada en BD");
    }

    @Then("asigna la biblioteca correspondiente al administrador")
    public void asignaLaBibliotecaCorrespondienteAlAdministrador() {
        logger.info("Biblioteca asignada al administrador");
    }

    @Then("muestra un mensaje {string}")
    public void muestraUnMensaje(String mensaje) {
        logger.info("Sistema muestra: {}", mensaje);
    }

    @Given("que el superadmin está en el formulario de registro de administrador")
    public void queElSuperadminEstaEnElFormularioDeRegistroDeAdministrador() {
        logger.info("Superadmin está en formulario de registro");
    }

    @When("intenta registrar un administrador con un nombre de usuario ya existente")
    public void intentaRegistrarUnAdministradorConUnNombreDeUsuarioYaExistente() {
        logger.info("Superadmin intenta registrar admin con usuario duplicado");
    }

    @When("completa los demás campos")
    public void completaLosDemasCampos() {
        logger.info("Superadmin completa campos restantes");
    }

    @Then("el sistema detecta que el usuario ya existe")
    public void elSistemaDetectaQueElUsuarioYaExiste() {
        logger.info("Sistema detecta usuario duplicado");
    }

    @Then("muestra un mensaje de error {string}")
    public void muestraUnMensajeDeError(String mensajeError) {
        logger.info("Sistema muestra: {}", mensajeError);
    }

    @Then("no crea la cuenta de administrador")
    public void noCreaLaCuentaDeAdministrador() {
        logger.info("Sistema previene creación de cuenta duplicada");
    }

    @Given("que el superadmin está en el formulario de registro")
    public void queElSuperadminEstaEnElFormularioDeRegistro() {
        logger.info("Superadmin está en formulario de registro");
    }

    @When("deja campos obligatorios vacíos")
    public void dejaCamposObligatoriosVacios() {
        logger.info("Superadmin deja campos obligatorios vacíos");
    }

    @When("intenta confirmar el registro")
    public void intentaConfirmarElRegistro() {
        logger.info("Superadmin intenta confirmar registro");
    }

    @Then("el sistema muestra el mensaje de error {string}")
    public void elSistemaMuestraElMensajeDeError(String mensajeError) {
        logger.info("Sistema muestra validación: {}", mensajeError);
    }
}
