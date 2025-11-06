Feature: Inicio de sesión de administrador
  Como Administrador de biblioteca
  Quiero iniciar sesión en la plataforma
  Para acceder al panel de administración de mi biblioteca

  Scenario: Administrador inicia sesión exitosamente
    Given que un administrador accede a la pantalla de login
    When ingresa sus credenciales válidas (usuario y contraseña)
    And hace clic en "Iniciar sesión"
    Then el sistema valida las credenciales contra la base de datos
    And autentica al administrador exitosamente
    And muestra el panel de administración con las funcionalidades de su biblioteca

  Scenario: Administrador ingresa credenciales incorrectas
    Given que un usuario accede como administrador a la pantalla de login
    When ingresa credenciales incorrectas
    And intenta acceder al sistema
    Then el sistema valida las credenciales
    And muestra un mensaje de error "Credenciales inválidas"
    And no otorga acceso al panel de administración
