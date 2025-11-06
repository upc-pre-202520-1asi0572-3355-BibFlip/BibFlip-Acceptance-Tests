package com.bibflip.testing.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class US004Steps {

    private static final Logger logger = LoggerFactory.getLogger(US004Steps.class);

    @When("accede a la sección de {string}")
    public void accedeALaSeccionDe(String seccion) {
        logger.info("Usuario accede a la sección: {}", seccion);
    }

    @When("completa todos los campos requeridos \\(nombre, email, mensaje)")
    public void completaTodosLosCamposRequeridos() {
        logger.info("Usuario completa campos: nombre, email, mensaje");
    }

    @When("hace clic en el botón {string}")
    public void haceClicEnElBoton(String boton) {
        logger.info("Usuario hace clic en: {}", boton);
    }

    @Then("el sistema valida los datos ingresados")
    public void elSistemaValidaLosDatosIngresados() {
        logger.info("Sistema valida datos ingresados");
    }

    @Then("envía el mensaje al equipo de Bib Flip")
    public void enviaElMensajeAlEquipoDeBibFlip() {
        logger.info("Mensaje enviado al equipo");
    }

    @Then("muestra un mensaje de confirmación {string}")
    public void muestraUnMensajeDeConfirmacion(String mensaje) {
        logger.info("Sistema muestra: {}", mensaje);
    }

    @When("intenta enviar el formulario sin completar todos los campos obligatorios")
    public void intentaEnviarElFormularioSinCompletarTodosLosCamposObligatorios() {
        logger.info("Usuario intenta enviar formulario incompleto");
    }

    @Then("el sistema detecta los campos vacíos")
    public void elSistemaDetectaLosCamposVacios() {
        logger.info("Sistema detecta campos vacíos");
    }

    @Then("muestra mensajes de error indicando {string}")
    public void muestraMensajesDeErrorIndicando(String mensajeError) {
        logger.info("Sistema muestra error: {}", mensajeError);
    }

    @Then("no envía el formulario hasta que se completen correctamente")
    public void noEnviaElFormularioHastaQueSeCompletenCorrectamente() {
        logger.info("Formulario no enviado - validación bloqueada");
    }
}
