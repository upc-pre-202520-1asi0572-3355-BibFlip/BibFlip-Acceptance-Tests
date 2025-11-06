Feature: Registro de cuenta de usuario
  Como Visitante de la plataforma
  Quiero crear una cuenta de estudiante
  Para poder acceder a las funcionalidades de reserva de cubículos

  Scenario: Registro exitoso de nuevo usuario
    Given que un visitante accede a la plataforma Bib Flip
    When hace clic en la opción "Registrarse"
    And completa el formulario con nombre de usuario válido y contraseña
    And acepta los términos y condiciones
    And hace clic en el botón "Crear cuenta"
    Then el sistema valida que el nombre de usuario no esté registrado
    And crea una nueva cuenta de estudiante en la base de datos
    And muestra un mensaje de confirmación "Cuenta creada exitosamente"

  Scenario: Intento de registro con usuario existente
    Given que un visitante accede al formulario de registro
    When intenta registrarse con un nombre de usuario ya existente en el sistema
    And completa los demás campos del formulario
    And hace clic en "Crear cuenta"
    Then el sistema detecta que el usuario ya existe
    And muestra un mensaje de error "El nombre de usuario ya está registrado"
    And no crea una nueva cuenta

  Scenario: Registro con campos vacíos
    Given que un visitante accede al formulario de registro
    When deja campos obligatorios vacíos
    And hace clic en "Crear cuenta"
    Then el sistema muestra el mensaje de error "Falta completar datos obligatorios"
