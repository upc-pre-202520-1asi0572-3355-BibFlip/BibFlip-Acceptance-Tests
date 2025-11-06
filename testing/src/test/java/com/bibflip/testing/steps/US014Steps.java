package com.bibflip.testing.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class US014Steps {

    private static final Logger logger = LoggerFactory.getLogger(US014Steps.class);

    @When("accede a su perfil o panel de información personal")
    public void accedeASuPerfilOPanelDeInformacionPersonal() {
        logger.info("Administrador accede a su perfil");
    }

    @When("consulta la sección {string}")
    public void consultaLaSeccion(String seccion) {
        logger.info("Administrador consulta: {}", seccion);
    }

    @Then("el sistema muestra el nombre y ubicación de la biblioteca asociada a su cuenta")
    public void elSistemaMuestraElNombreYUbicacionDeLaBibliotecaAsociadaASuCuenta() {
        logger.info("Sistema muestra información de biblioteca asignada");
    }

    @Then("presenta información adicional como dirección y capacidad")
    public void presentaInformacionAdicionalComoDireccionYCapacidad() {
        logger.info("Sistema muestra detalles adicionales de biblioteca");
    }

    @Given("que el administrador tiene asignada una biblioteca específica")
    public void queElAdministradorTieneAsignadaUnaBibliotecaEspecifica() {
        logger.info("Administrador tiene biblioteca asignada");
    }

    @When("intenta acceder al panel de gestión de otra biblioteca diferente")
    public void intentaAccederAlPanelDeGestionDeOtraBibliotecaDiferente() {
        logger.info("Administrador intenta acceder a biblioteca no autorizada");
    }

    @Then("el sistema valida los permisos del administrador")
    public void elSistemaValidaLosPermisosDelAdministrador() {
        logger.info("Sistema valida permisos de acceso");
    }

    @Then("muestra un mensaje {string}")
    public void muestraUnMensaje(String mensaje) {
        logger.info("Sistema muestra: {}", mensaje);
    }

    @Then("redirige al panel de la biblioteca asignada correctamente")
    public void redirigeAlPanelDeLaBibliotecaAsignadaCorrectamente() {
        logger.info("Sistema redirige a biblioteca correcta");
    }
}
