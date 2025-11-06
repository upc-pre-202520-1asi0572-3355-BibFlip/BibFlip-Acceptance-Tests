Feature: Ver la biblioteca asignada
  Como Administrador de biblioteca
  Quiero ver los detalles de la biblioteca asignada a mi cuenta
  Para confirmar mi ámbito de gestión y ubicación

  Scenario: Administrador consulta su biblioteca asignada
    Given que el administrador ha iniciado sesión en el sistema
    When accede a su perfil o panel de información personal
    And consulta la sección "Biblioteca asignada"
    Then el sistema muestra el nombre y ubicación de la biblioteca asociada a su cuenta
    And presenta información adicional como dirección y capacidad

  Scenario: Administrador intenta acceder a biblioteca no asignada
    Given que el administrador tiene asignada una biblioteca específica
    When intenta acceder al panel de gestión de otra biblioteca diferente
    Then el sistema valida los permisos del administrador
    And muestra un mensaje "No tienes permisos para acceder a esta biblioteca"
    And redirige al panel de la biblioteca asignada correctamente
