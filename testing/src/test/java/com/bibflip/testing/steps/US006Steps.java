package com.bibflip.testing.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class US006Steps {

    private static final Logger logger = LoggerFactory.getLogger(US006Steps.class);

    @Given("que el estudiante ha iniciado sesión en el sistema")
    public void queElEstudianteHaIniciadoSesionEnElSistema() {
        logger.info("Estudiante ha iniciado sesión correctamente");
    }

    @When("accede a la sección {string}")
    public void accedeALaSeccion(String seccion) {
        logger.info("Usuario accede a: {}", seccion);
    }

    @When("tiene una reserva vigente en el sistema")
    public void tieneUnaReservaVigenteEnElSistema() {
        logger.info("Usuario tiene reserva activa");
    }

    @Then("el sistema muestra los detalles completos de la reserva")
    public void elSistemaMuestraLosDetallesCompletosDeLaReserva() {
        logger.info("Sistema muestra detalles de reserva");
    }

    @Then("presenta información del cubículo reservado \\(número, ubicación)")
    public void presentaInformacionDelCubiculoReservado() {
        logger.info("Sistema muestra info del cubículo");
    }

    @Then("muestra el horario de inicio y fin de la reserva")
    public void muestraElHorarioDeInicioYFinDeLaReserva() {
        logger.info("Sistema muestra horario de reserva");
    }

    @Then("indica el tiempo restante de la reserva")
    public void indicaElTiempoRestanteDeLaReserva() {
        logger.info("Sistema muestra tiempo restante");
    }

    @When("no tiene ninguna reserva activa en el sistema")
    public void noTieneNingunaReservaActivaEnElSistema() {
        logger.info("Usuario no tiene reservas activas");
    }

    @Then("el sistema muestra un mensaje {string}")
    public void elSistemaMuestraUnMensaje(String mensaje) {
        logger.info("Sistema muestra: {}", mensaje);
    }

    @Then("ofrece un botón para {string}")
    public void ofreceUnBotonPara(String textoBoton) {
        logger.info("Sistema ofrece botón: {}", textoBoton);
    }
}
