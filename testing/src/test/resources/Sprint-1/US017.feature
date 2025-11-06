Feature: Registro de cuenta de administrador
  Como Superadministrador del sistema
  Quiero registrar nuevas cuentas de administrador
  Para asignarles la gestión de bibliotecas específicas

  Scenario: Superadmin registra nuevo administrador exitosamente
    Given que el superadmin ha iniciado sesión en el sistema
    When accede a la sección "Gestión de Administradores"
    And hace clic en "Registrar nuevo administrador"
    And completa el formulario con nombre de usuario, contraseña y biblioteca asignada
    And confirma el registro
    Then el sistema valida que el nombre de usuario no exista
    And crea una nueva cuenta de administrador en la base de datos
    And asigna la biblioteca correspondiente al administrador
    And muestra un mensaje "Administrador registrado exitosamente"

  Scenario: Intento de registro con usuario existente
    Given que el superadmin está en el formulario de registro de administrador
    When intenta registrar un administrador con un nombre de usuario ya existente
    And completa los demás campos
    And confirma el registro
    Then el sistema detecta que el usuario ya existe
    And muestra un mensaje de error "El nombre de usuario ya está registrado"
    And no crea la cuenta de administrador

  Scenario: Registro con campos vacíos
    Given que el superadmin está en el formulario de registro
    When deja campos obligatorios vacíos
    And intenta confirmar el registro
    Then el sistema muestra el mensaje de error "Falta completar datos obligatorios"
