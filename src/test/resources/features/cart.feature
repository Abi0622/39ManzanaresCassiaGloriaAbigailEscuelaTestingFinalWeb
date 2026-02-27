#language: es
@carrito @regression

Característica: Gestión del carrito

  Como QA
  Quiero validar el comportamiento del carrito
  Para asegurar que los productos se gestionen correctamente

  Antecedentes:
    Dado que el usuario se encuentra en la página de login
    Cuando el usuario inicia sesión con credenciales válidas


  @CART-HAPPY-01 @happypath
  Escenario: Agregar 1 producto
    Cuando agrega 1 producto al carrito
    Entonces el carrito debe contener 1 producto
    Y el badge debe mostrar "1"

  @CART-HAPPY-02 @happypath
  Escenario: Agregar 2 productos
    Cuando agrega 2 productos al carrito
    Entonces el carrito debe contener 2 producto
    Y el badge debe mostrar "2"

  @CART-HAPPY-03 @happypath
  Escenario: Remover producto
    Dado que agrega 1 producto al carrito
    Cuando remueve el producto del carrito
    Entonces el carrito debe estar vacío
    Y el badge no debe mostrarse

  @CART-HAPPY-04 @happypath
  Escenario: Validar badge del carrito
    Cuando agrega 1 producto al carrito
    Entonces el badge debe mostrar "1"


  @CART-UNHAPPY-01 @unhappypath
  Escenario: Carrito vacío
    Cuando abre el carrito sin agregar productos
    Entonces el carrito debe estar vacío

  @CART-UNHAPPY-02 @unhappypath
  Escenario: Intentar checkout sin productos
    Cuando intenta hacer checkout sin productos
    Entonces debe avanzar al checkout aun sin productos

  @CART-UNHAPPY-03 @unhappypath
  Escenario: Acceso directo al carrito sin login
    Dado el usuario no inició sesión
    Cuando intenta acceder directamente al carrito
    Entonces debe ser redirigido al login desde carrito