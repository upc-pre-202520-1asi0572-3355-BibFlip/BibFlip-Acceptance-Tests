Feature: Reservar un cubículo
  Como Estudiante registrado
  Quiero reservar un cubículo disponible
  Para asegurar un espacio de estudio en la biblioteca

  Scenario: Reserva exitosa de cubículo disponible
    Given que el estudiante ha iniciado sesión en el sistema
    When accede a la sección "Explorar Sedes"
    And selecciona una biblioteca específica
    And elige la hora aproximada de estadía
    And selecciona un cubículo disponible de la lista mostrada
    And confirma los detalles de la reserva
    Then el sistema valida la disponibilidad del cubículo
    And registra la reserva en la base de datos
    And actualiza el estado del cubículo a "Reservado"
    And muestra un mensaje de confirmación "Reserva realizada exitosamente"

  Scenario: Intento de reserva con reserva activa existente
    Given que el estudiante ha iniciado sesión en el sistema
    When ya tiene una reserva activa en el sistema
    And intenta crear una nueva reserva
    Then el sistema detecta la reserva activa existente
    And muestra un mensaje "Ya tienes una reserva activa. No puedes realizar otra reserva"
    And no permite continuar con la nueva reserva
