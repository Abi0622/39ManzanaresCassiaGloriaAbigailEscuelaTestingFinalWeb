  #language: es
  @login @regression
  Característica: Automatizar el módulo de Login SauceDemo

    Como QA
    Quiero validar el comportamiento del login
    Para asegurar acceso correcto al sistema

    Antecedentes:
    Dado que el usuario se encuentra en la página de login

    @LOGIN-HAPPY-01 @happypath
    Escenario: Login exitoso
      Cuando el usuario inicia sesión con credenciales válidas
      Entonces debe visualizar la página de productos

    @LOGIN-HAPPY-02 @happypath
    Escenario: Validar título Products
      Cuando el usuario inicia sesión con credenciales válidas
      Entonces debe visualizar el título "Products"

    @LOGIN-HAPPY-03 @happypath
    Escenario: Login y actualiza página
      Cuando el usuario inicia sesión con credenciales válidas
      Y refresca la página
      Entonces debe permanecer en productos

    @LOGIN-HAPPY-04 @happypath
    Escenario: Login y cerrar sesión
      Cuando el usuario inicia sesión con credenciales válidas
      Y cierra sesión
      Entonces debe regresar al login

    @LOGIN-UNHAPPY-01 @unhappypath
    Escenario: Usuario bloqueado
      Cuando el usuario intenta iniciar sesión con usuario bloqueado
      Entonces debe visualizar mensaje de error de usuario bloqueado

    @LOGIN-UNHAPPY-02 @unhappypath
    Escenario: Contraseña incorrecta
      Cuando el usuario intenta iniciar sesión con contraseña incorrecta
      Entonces debe visualizar mensaje de credenciales inválidas

    @LOGIN-UNHAPPY-03 @unhappypath
    Escenario: Usuario vacío
      Cuando el usuario intenta iniciar sesión sin usuario
      Entonces debe visualizar mensaje de usuario requerido

    @LOGIN-UNHAPPY-04 @unhappypath
    Escenario: Password vacío
      Cuando el usuario intenta iniciar sesión sin contraseña
      Entonces debe visualizar mensaje de contraseña requerida