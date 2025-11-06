Feature: Inicio de sesión de usuario
  Como Estudiante registrado
  Quiero iniciar sesión en la plataforma
  Para acceder a las funcionalidades de reserva y gestión de cubículos

  Scenario: Inicio de sesión exitoso con credenciales válidas
    Given que un estudiante registrado accede a la pantalla de login
    When ingresa su nombre de usuario correcto
    And ingresa su contraseña correcta
    And hace clic en el botón "Iniciar sesión"
    Then el sistema valida las credenciales contra la base de datos
    And autentica al estudiante exitosamente
    And redirige al dashboard principal del estudiante

  Scenario: Intento de inicio de sesión con credenciales incorrectas
    Given que un usuario accede a la pantalla de login
    When ingresa credenciales incorrectas (usuario o contraseña inválidos)
    And hace clic en "Iniciar sesión"
    Then el sistema valida las credenciales
    And muestra un mensaje de error "Usuario o contraseña incorrectos"
    And no otorga acceso al sistema
