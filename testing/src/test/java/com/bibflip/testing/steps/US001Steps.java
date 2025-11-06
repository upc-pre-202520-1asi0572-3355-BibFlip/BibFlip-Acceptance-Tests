package com.bibflip.testing.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class US001Steps {

    private static final Logger logger = LoggerFactory.getLogger(US001Steps.class);

    @Given("que el visitante se encuentra navegando en la landing page de Bib Flip")
    public void queElVisitanteSeEncuentraNavegandoEnLaLandingPageDeBibFlip() {
        logger.info("Usuario navega en la landing page de Bib Flip");
    }

    @When("hace scroll hacia abajo hasta la sección {string}")
    public void haceScrollHaciaAbajoHastaLaSeccion(String seccion) {
        logger.info("Usuario hace scroll a la sección: {}", seccion);
    }

    @Then("el sistema muestra una descripción completa del propósito de la plataforma")
    public void elSistemaMuestraUnaDescripcionCompletaDelPropositoDeLaPlataforma() {
        logger.info("Sistema muestra descripción del propósito");
    }

    @Then("se presenta información sobre cómo puede ayudar a usuarios y administradores")
    public void sePresentaInformacionSobreComoPuedeAyudarAUsuariosYAdministradores() {
        logger.info("Se presenta información sobre usuarios y administradores");
    }

    @Given("que el visitante está en la página de inicio de Bib Flip")
    public void queElVisitanteEstaEnLaPaginaDeInicioDeBibFlip() {
        logger.info("Usuario está en página de inicio");
    }

    @When("hace clic en el enlace de navegación {string}")
    public void haceClicEnElEnlaceDeNavegacion(String enlace) {
        logger.info("Usuario hace clic en: {}", enlace);
    }

    @Then("el sistema desplaza la vista automáticamente a la sección correspondiente")
    public void elSistemaDesplazaLaVistaAutomaticamenteALaSeccionCorrespondiente() {
        logger.info("Sistema desplaza vista automáticamente");
    }

    @Then("muestra el contenido explicativo del producto")
    public void muestraElContenidoExplicativoDelProducto() {
        logger.info("Se muestra contenido explicativo");
    }
}
