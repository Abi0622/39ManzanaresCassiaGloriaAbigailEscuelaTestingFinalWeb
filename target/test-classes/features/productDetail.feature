#language: es
@detalle @regression

Característica: Gestión del detalle de producto

  Como QA
  Quiero validar el comportamiento del detalle del producto
  Para asegurar que la información y acciones funcionen correctamente

  Antecedentes:
    Dado que el usuario se encuentra en la página de login
    Cuando el usuario inicia sesión con credenciales válidas
    Y hace clic en un producto

  @DETAIL-HAPPY-01 @happypath
  Escenario: Abrir detalle correctamente
    Entonces debe abrir el detalle correctamente

  @DETAIL-HAPPY-02 @happypath
  Escenario: Validar nombre del producto
    Entonces debe validar nombre del producto "Sauce Labs Backpack"

  @DETAIL-HAPPY-03 @happypath
  Escenario: Validar precio del producto
    Entonces debe validar precio "$29.99"

  @DETAIL-HAPPY-04 @happypath
  Escenario: Agregar producto desde detalle
    Cuando agrega producto desde detalle
    Entonces debe cambiar el botón a Remove


  @DETAIL-UNHAPPY-01 @unhappypath
  Escenario: Acceso directo a URL sin login
    Dado el usuario intenta acceder directamente al detalle sin login
    Entonces debe ser redirigido al login desde detalle

  @DETAIL-UNHAPPY-02 @unhappypath
  Escenario: Refrescar detalle con sesión activa
    Cuando refresca la página de detalle
    Entonces debe abrir el detalle correctamente

  @DETAIL-UNHAPPY-03 @unhappypath
  Escenario: Botón Back funciona correctamente
    Cuando presiona botón Back
    Entonces debe regresar al inventario

  @DETAIL-UNHAPPY-04 @unhappypath
  Escenario: Remover producto sin haberlo agregado
    Cuando remueve producto desde detalle sin haberlo agregado
    Entonces no debe mostrarse error inesperado