Feature: Visualizar reservas realizadas
  Como Administrador de biblioteca
  Quiero visualizar todas las reservas realizadas en mi biblioteca
  Para monitorear el uso de los cubículos y gestionar las reservas

  Scenario: Administrador visualiza todas las reservas de su biblioteca
    Given que el administrador ha iniciado sesión en el sistema
    When accede a su panel de gestión de biblioteca
    And hace clic en la sección "Visualizar Reservas"
    Then el sistema recupera todas las reservas asociadas a esa biblioteca
    And muestra una lista con información de usuario, cubículo, fecha y hora
    And presenta los datos en formato tabular ordenado por fecha

  Scenario: Administrador filtra reservas por fecha
    Given que el administrador está visualizando las reservas
    When aplica un filtro por fecha específica
    And confirma el filtro
    Then el sistema procesa los criterios de búsqueda
    And muestra solo las reservas que coinciden con la fecha seleccionada
