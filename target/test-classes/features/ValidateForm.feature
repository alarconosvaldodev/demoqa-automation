Feature: Caso 2 - Nested Frames y Practice Form
  Como usuario
  Quiero registrarme y probar módulos adicionales
  Para verificar marcos anidados y formularios

  Scenario: Flujo completo de Nested Frames y Practice Form
    Given que abro la página de login
    And inicio sesión con "test02" "Test2023*"
    And navego al módulo Nested Frames
    Then extraigo y muestro el texto del Parent Frame
    And extraigo y muestro el texto del Child Iframe
    When lleno el formulario de práctica con datos válidos
    And elimino la cuenta en el módulo Profile
    Then valido que no me permita iniciar sesión con "test02" "Test2023*"
