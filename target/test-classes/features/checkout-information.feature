#language: es
@information @regression

Característica: Checkout - Información del cliente

  Antecedentes:
    Dado que el usuario se encuentra en la página de login
    Cuando el usuario inicia sesión con credenciales válidas
    Y agrega un producto al carrito
    Y accede al checkout

  #################################
  # 🎯 HAPPY PATH
  #################################

  @CHECKOUT-INFO-HAPPY-01
  Escenario: Completar datos válidos
    Cuando completa los datos válidos del checkout
    Entonces debe navegar al resumen de compra

  @CHECKOUT-INFO-HAPPY-02
  Escenario: Cancelar correctamente
    Cuando cancela el checkout
    Entonces debe regresar al carrito

  @CHECKOUT-INFO-HAPPY-03
  Escenario: Validar que los campos mantienen el formato correcto
    Cuando ingresa datos válidos sin continuar
    Entonces los campos deben mantener formato correcto

  @CHECKOUT-INFO-HAPPY-04
  Escenario: Navegar al resumen y volver atrás
    Cuando completa los datos válidos del checkout
    Y regresa desde el resumen
    Entonces debe volver a la pantalla de información

  #################################
  # ❌ UNHAPPY PATH
  #################################

  @CHECKOUT-INFO-UNHAPPY-01
  Escenario: Intentar continuar sin nombre
    Cuando intenta continuar sin nombre
    Entonces debe visualizar mensaje de error "First Name is required"

  @CHECKOUT-INFO-UNHAPPY-02
  Escenario: Intentar continuar sin apellido
    Cuando intenta continuar sin apellido
    Entonces debe visualizar mensaje de error "Last Name is required"

  @CHECKOUT-INFO-UNHAPPY-03
  Escenario: Intentar continuar sin postal code
    Cuando intenta continuar sin postal code
    Entonces debe visualizar mensaje de error "Postal Code is required"

  @CHECKOUT-INFO-UNHAPPY-04
  Escenario: Intentar continuar con todos los campos vacíos
    Cuando intenta continuar con todos los campos vacíos
    Entonces debe visualizar mensaje de error "First Name is required"