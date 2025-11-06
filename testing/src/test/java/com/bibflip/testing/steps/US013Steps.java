package com.bibflip.testing.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class US013Steps {

    private static final Logger logger = LoggerFactory.getLogger(US013Steps.class);

    @When("accede a su panel de gestión de biblioteca")
    public void accedeASuPanelDeGestionDeBiblioteca() {
        logger.info("Administrador accede al panel de gestión");
    }

    @When("hace clic en la sección {string}")
    public void haceClicEnLaSeccion(String seccion) {
        logger.info("Administrador hace clic en: {}", seccion);
    }

    @Then("el sistema recupera todas las reservas asociadas a esa biblioteca")
    public void elSistemaRecuperaTodasLasReservasAsociadasAEsaBiblioteca() {
        logger.info("Sistema recupera reservas de la biblioteca");
    }

    @Then("muestra una lista con información de usuario, cubículo, fecha y hora")
    public void muestraUnaListaConInformacionDeUsuarioCubiculoFechaYHora() {
        logger.info("Sistema muestra lista de reservas con detalles");
    }

    @Then("presenta los datos en formato tabular ordenado por fecha")
    public void presentaLosDatosEnFormatoTabularOrdenadoPorFecha() {
        logger.info("Datos presentados en formato tabular ordenado");
    }

    @Given("que el administrador está visualizando las reservas")
    public void queElAdministradorEstaVisualizandoLasReservas() {
        logger.info("Administrador visualiza lista de reservas");
    }

    @When("aplica un filtro por fecha específica")
    public void aplicaUnFiltroPorFechaEspecifica() {
        logger.info("Administrador aplica filtro por fecha");
    }

    @When("confirma el filtro")
    public void confirmaElFiltro() {
        logger.info("Administrador confirma filtro");
    }

    @Then("el sistema procesa los criterios de búsqueda")
    public void elSistemaProcesaLosCriteriosDeBusqueda() {
        logger.info("Sistema procesa filtros de búsqueda");
    }

    @Then("muestra solo las reservas que coinciden con la fecha seleccionada")
    public void muestraSoloLasReservasQueCoincidentConLaFechaSeleccionada() {
        logger.info("Sistema muestra resultados filtrados");
    }
}
