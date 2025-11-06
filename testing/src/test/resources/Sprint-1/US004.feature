Feature: Usar el formulario de contacto
  Como Visitante de la landing page
  Quiero usar el formulario de contacto
  Para comunicarme con el equipo de Bib Flip y resolver mis dudas

  Scenario: Envío exitoso del formulario de contacto
    Given que el visitante se encuentra en la landing page de Bib Flip
    When accede a la sección de "Contacto"
    And completa todos los campos requeridos (nombre, email, mensaje)
    And hace clic en el botón "Enviar"
    Then el sistema valida los datos ingresados
    And envía el mensaje al equipo de Bib Flip
    And muestra un mensaje de confirmación "Tu mensaje ha sido enviado exitosamente"

  Scenario: Intento de envío con campos incompletos
    Given que el visitante está en el formulario de contacto
    When intenta enviar el formulario sin completar todos los campos obligatorios
    And hace clic en el botón "Enviar"
    Then el sistema detecta los campos vacíos
    And muestra mensajes de error indicando "Falta completar datos obligatorios"
    And no envía el formulario hasta que se completen correctamente
