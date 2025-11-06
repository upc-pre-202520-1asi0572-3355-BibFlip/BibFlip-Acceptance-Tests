Feature: Eliminar cubículos
  Como Administrador de biblioteca
  Quiero eliminar cubículos del sistema
  Para mantener actualizado el inventario de espacios disponibles

  Scenario: Administrador elimina cubículo exitosamente
    Given que el administrador ha iniciado sesión en el sistema
    When accede al panel de gestión de cubículos de su biblioteca
    And selecciona un cubículo que no tiene reservas activas
    And hace clic en la opción "Eliminar"
    And confirma la acción de eliminación
    Then el sistema valida que el cubículo no tenga reservas activas
    And elimina el cubículo de la base de datos
    And muestra un mensaje "Cubículo eliminado exitosamente"

  Scenario: Intento de eliminar cubículo con reservas activas
    Given que el administrador selecciona un cubículo para eliminar
    When el cubículo tiene reservas activas o futuras asociadas
    And intenta confirmar la eliminación
    Then el sistema detecta las reservas vinculadas
    And muestra un mensaje "No se puede eliminar: el cubículo tiene reservas activas"
    And no elimina el cubículo del sistema
