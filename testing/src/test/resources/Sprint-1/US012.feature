Feature: Agregar nuevos cubículos
  Como Administrador de biblioteca
  Quiero agregar nuevos cubículos al sistema
  Para incrementar la disponibilidad de espacios de estudio en mi biblioteca

  Scenario: Administrador agrega cubículo exitosamente
    Given que el administrador ha iniciado sesión en el sistema
    When accede al panel de administración de su biblioteca
    And selecciona la opción "Agregar cubículo"
    And completa el formulario con número de cubículo y capacidad de asientos
    And confirma la acción
    Then el sistema valida que no exista un cubículo con el mismo número en la sede
    And registra el nuevo cubículo en la base de datos
    And muestra un mensaje de confirmación "Cubículo agregado exitosamente"

  Scenario: Intento de agregar cubículo duplicado
    Given que el administrador está en el panel de administración
    When intenta agregar un cubículo con un número ya existente en la biblioteca
    And completa el formulario
    And confirma la acción
    Then el sistema detecta la duplicidad
    And muestra un mensaje de error "Ya existe un cubículo con ese número en esta biblioteca"
    And no registra el cubículo duplicado

  Scenario: Agregar cubículo con campos vacíos
    Given que el administrador está en el formulario de agregar cubículo
    When deja campos obligatorios vacíos
    And intenta confirmar la acción
    Then el sistema muestra el mensaje de error "Falta completar datos obligatorios"
