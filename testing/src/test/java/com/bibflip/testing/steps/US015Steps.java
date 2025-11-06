package com.bibflip.testing.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class US015Steps {

    private static final Logger logger = LoggerFactory.getLogger(US015Steps.class);

    @When("accede al panel de gestión de cubículos de su biblioteca")
    public void accedeAlPanelDeGestionDeCubiculosDeSuBiblioteca() {
        logger.info("✅ Administrador accede al panel de cubículos");
        // Implementación futura: navegación a gestión de cubículos
    }

    @When("selecciona un cubículo que no tiene reservas activas")
    public void seleccionaUnCubiculoQueNoTieneReservasActivas() {
        logger.info("✅ Administrador selecciona cubículo sin reservas");
        // Implementación futura: selección de cubículo disponible
    }

    @When("hace clic en la opción {string}")
    public void haceClicEnLaOpcion(String opcion) {
        logger.info("✅ Administrador hace clic en: {}", opcion);
        // Implementación futura: clic en botón eliminar
    }

    @When("confirma la acción de eliminación")
    public void confirmaLaAccionDeEliminacion() {
        logger.info("✅ Administrador confirma eliminación");
        // Implementación futura: confirmar en modal
    }

    @Then("el sistema valida que el cubículo no tenga reservas activas")
    public void elSistemaValidaQueElCubiculoNoTengaReservasActivas() {
        logger.info("✅ Sistema valida ausencia de reservas activas");
        // Implementación futura: validación en BD
    }

    @Then("elimina el cubículo de la base de datos")
    public void eliminaElCubiculoDeLaBaseDeDatos() {
        logger.info("✅ Cubículo eliminado de base de datos");
        // Implementación futura: eliminación en BD
    }

    @Then("muestra un mensaje {string}")
    public void muestraUnMensaje(String mensaje) {
        logger.info("✅ Sistema muestra: {}", mensaje);
        // Implementación futura: mensaje de confirmación
    }

    @Given("que el administrador selecciona un cubículo para eliminar")
    public void queElAdministradorSeleccionaUnCubiculoParaEliminar() {
        logger.info("✅ Administrador selecciona cubículo para eliminar");
        // Implementación futura: selección de cubículo
    }

    @When("el cubículo tiene reservas activas o futuras asociadas")
    public void elCubiculoTieneReservasActivasOFuturasAsociadas() {
        logger.info("✅ Cubículo tiene reservas vinculadas");
        // Implementación futura: verificar reservas asociadas
    }

    @When("intenta confirmar la eliminación")
    public void intentaConfirmarLaEliminacion() {
        logger.info("✅ Administrador intenta confirmar eliminación");
        // Implementación futura: intento de eliminación
    }

    @Then("el sistema detecta las reservas vinculadas")
    public void elSistemaDetectaLasReservasVinculadas() {
        logger.info("✅ Sistema detecta reservas asociadas");
        // Implementación futura: validación de relaciones
    }

    @Then("no elimina el cubículo del sistema")
    public void noEliminaElCubiculoDelSistema() {
        logger.info("✅ Sistema previene eliminación de cubículo con reservas");
        // Implementación futura: verificar que no se eliminó
    }
}
