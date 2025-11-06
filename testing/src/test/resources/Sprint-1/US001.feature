Feature: Visualizar sección "¿Qué es Bib Flip?"
  Como Visitante de la landing page
  Quiero visualizar la sección "¿Qué es Bib Flip?"
  Para conocer el propósito y funcionalidades de la plataforma

  Scenario: Usuario visualiza la sección mediante scroll
    Given que el visitante se encuentra navegando en la landing page de Bib Flip
    When hace scroll hacia abajo hasta la sección "¿Qué es Bib Flip?"
    Then el sistema muestra una descripción completa del propósito de la plataforma
    And se presenta información sobre cómo puede ayudar a usuarios y administradores

  Scenario: Usuario accede mediante botón de navegación
    Given que el visitante está en la página de inicio de Bib Flip
    When hace clic en el enlace de navegación "¿Qué es Bib Flip?"
    Then el sistema desplaza la vista automáticamente a la sección correspondiente
    And muestra el contenido explicativo del producto
