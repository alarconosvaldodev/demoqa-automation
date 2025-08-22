Feature: Caso 1 - Book Store Application
  Como usuario
  Quiero registrarme en el portal
  Para gestionar mi colección de libros y eliminar mi cuenta

  Scenario: Flujo completo de registro y gestión de libros
    Given que abro la página de login
    When inicio sesión con "test01" "Test2023*"
    And agrego el libro "Programming JavaScript" a mi colección
    And verifico en mi perfil que el libro "Programming JavaScript" está en la colección
    And agrego el libro "Understanding ECMAScript 6" a mi colección
    And elimino el libro "Programming JavaScript"
    And elimino la cuenta en el módulo Profile
    Then valido que no me permita iniciar sesión con "test01" "Test2023*"
