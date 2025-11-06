package com.bibflip.testing.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class US011Steps {

    private static final Logger logger = LoggerFactory.getLogger(US011Steps.class);

    @Given("que un estudiante registrado accede a la pantalla de login")
    public void queUnEstudianteRegistradoAccedeALaPantallaDeLogin() {
        logger.info("Estudiante accede a pantalla de login");
        // Implementación futura: navegación a login
    }

    @When("ingresa su nombre de usuario correcto")
    public void ingresaSuNombreDeUsuarioCorrecto() {
        logger.info("Usuario ingresa nombre de usuario correcto");
        // Implementación futura: completar campo username
    }

    @When("ingresa su contraseña correcta")
    public void ingresaSuContrasenaCorrecta() {
        logger.info("Usuario ingresa contraseña correcta");
        // Implementación futura: completar campo password
    }

    @When("hace clic en el botón {string}")
    public void haceClicEnElBoton(String boton) {
        logger.info("Usuario hace clic en: {}", boton);
        // Implementación futura: clic en botón login
    }

    @Then("el sistema valida las credenciales contra la base de datos")
    public void elSistemaValidaLasCredencialesContraLaBaseDeDatos() {
        logger.info("Sistema valida credenciales en BD");
        // Implementación futura: consulta de autenticación
    }

    @Then("autentica al estudiante exitosamente")
    public void autenticaAlEstudianteExitosamente() {
        logger.info("Estudiante autenticado correctamente");
        // Implementación futura: verificar token de sesión
    }

    @Then("redirige al dashboard principal del estudiante")
    public void redirigeAlDashboardPrincipalDelEstudiante() {
        logger.info("Sistema redirige a dashboard de estudiante");
        // Implementación futura: verificar redirección a /dashboard
    }

    @Given("que un usuario accede a la pantalla de login")
    public void queUnUsuarioAccedeALaPantallaDeLogin() {
        logger.info("Usuario accede a pantalla de login");
        // Implementación futura: navegación a login
    }

    @When("ingresa credenciales incorrectas \\(usuario o contraseña inválidos)")
    public void ingresaCredencialesIncorrectas() {
        logger.info("Usuario ingresa credenciales incorrectas");
        // Implementación futura: ingresar datos inválidos
    }

    @Then("el sistema valida las credenciales")
    public void elSistemaValidaLasCredenciales() {
        logger.info("Sistema valida credenciales");
        // Implementación futura: proceso de validación
    }

    @Then("muestra un mensaje de error {string}")
    public void muestraUnMensajeDeError(String mensajeError) {
        logger.info("Sistema muestra: {}", mensajeError);
        // Implementación futura: verificar mensaje de error
    }

    @Then("no otorga acceso al sistema")
    public void noOtorgaAccesoAlSistema() {
        logger.info("Sistema deniega acceso");
        // Implementación futura: verificar que permanece en login
    }
}
