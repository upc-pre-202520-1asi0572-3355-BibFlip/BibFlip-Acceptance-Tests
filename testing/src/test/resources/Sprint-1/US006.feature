Feature: Visualizar reserva activa
  Como Estudiante registrado
  Quiero visualizar mi reserva activa
  Para conocer los detalles del cubículo reservado y el tiempo restante

  Scenario: Usuario visualiza su reserva activa existente
    Given que el estudiante ha iniciado sesión en el sistema
    When accede a la sección "Mi Reserva Activa"
    And tiene una reserva vigente en el sistema
    Then el sistema muestra los detalles completos de la reserva
    And presenta información del cubículo reservado (número, ubicación)
    And muestra el horario de inicio y fin de la reserva
    And indica el tiempo restante de la reserva

  Scenario: Usuario sin reserva activa intenta visualizar
    Given que el estudiante ha iniciado sesión en el sistema
    When accede a la sección "Mi Reserva Activa"
    And no tiene ninguna reserva activa en el sistema
    Then el sistema muestra un mensaje "No tienes reservas activas en este momento"
    And ofrece un botón para "Realizar nueva reserva"
