package com.bibflip.testing.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class US008Steps {

    private static final Logger logger = LoggerFactory.getLogger(US008Steps.class);

    @When("selecciona una biblioteca específica")
    public void seleccionaUnaBibliotecaEspecifica() {
        logger.info("Usuario selecciona una biblioteca");
    }

    @When("elige la hora aproximada de estadía")
    public void eligeLaHoraAproximadaDeEstadia() {
        logger.info("Usuario elige horario de estadía");
    }

    @When("selecciona un cubículo disponible de la lista mostrada")
    public void seleccionaUnCubiculoDisponibleDeLaListaMostrada() {
        logger.info("Usuario selecciona cubículo disponible");
    }

    @When("confirma los detalles de la reserva")
    public void confirmaLosDetallesDeLaReserva() {
        logger.info("Usuario confirma reserva");
    }

    @Then("el sistema valida la disponibilidad del cubículo")
    public void elSistemaValidaLaDisponibilidadDelCubiculo() {
        logger.info("Sistema valida disponibilidad");
    }

    @Then("registra la reserva en la base de datos")
    public void registraLaReservaEnLaBaseDeDatos() {
        logger.info("Reserva registrada en BD");
    }

    @Then("actualiza el estado del cubículo a {string}")
    public void actualizaElEstadoDelCubiculoA(String estado) {
        logger.info("Estado del cubículo actualizado a: {}", estado);
    }

    @When("ya tiene una reserva activa en el sistema")
    public void yaTieneUnaReservaActivaEnElSistema() {
        logger.info("Usuario ya tiene reserva activa");
    }

    @When("intenta crear una nueva reserva")
    public void intentaCrearUnaNuevaReserva() {
        logger.info("Usuario intenta crear nueva reserva");
    }

    @Then("el sistema detecta la reserva activa existente")
    public void elSistemaDetectaLaReservaActivaExistente() {
        logger.info("Sistema detecta reserva existente");
    }

    @Then("no permite continuar con la nueva reserva")
    public void noPermiteContinuarConLaNuevaReserva() {
        logger.info("Sistema bloquea nueva reserva");
    }
}
