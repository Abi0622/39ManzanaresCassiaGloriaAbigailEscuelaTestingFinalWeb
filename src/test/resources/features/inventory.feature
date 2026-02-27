#language: es
@inventario @regression

Característica: Gestión del inventario de productos

  Antecedentes:
    Dado que el usuario se encuentra en la página de login
    Cuando el usuario inicia sesión con credenciales válidas

  @INVENTORY-HAPPY-01 @happypath
  Escenario: Visualizar los 6 productos del inventario
    Entonces debe visualizar 6 productos en pantalla

  @INVENTORY-HAPPY-02 @happypath
  Escenario: Ordenar productos de A-Z correctamente
    Cuando selecciona el filtro A-Z
    Entonces los productos deben ordenarse alfabéticamente ascendente

  @INVENTORY-HAPPY-03 @happypath
  Escenario: Ordenar productos de Z-A correctamente
    Cuando selecciona el filtro Z-A
    Entonces los productos deben ordenarse alfabéticamente descendente

  @INVENTORY-HAPPY-04 @happypath
  Escenario: Ordenar productos por precio menor a mayor
    Cuando selecciona el filtro precio menor a mayor
    Entonces los productos deben ordenarse por precio ascendente

  @INVENTORY-UNHAPPY-01 @unhappypath
  Escenario: Intentar acceder al inventario sin login
    Dado el usuario no ha iniciado sesión
    Cuando intenta acceder a la página de inventario
    Entonces debe ser redirigido al login

  @INVENTORY-UNHAPPY-02 @unhappypath
  Escenario: Refrescar página sin sesión activa
    Dado el usuario no tiene sesión activa
    Cuando refresca la página de inventario
    Entonces debe ser redirigido al login

  @INVENTORY-UNHAPPY-03 @unhappypath
  Escenario: Validar que no exista filtro inválido
    Entonces el sistema no debe mostrar opciones de filtro inexistentes

  @INVENTORY-UNHAPPY-04 @unhappypath
  Escenario: Validar que no exista error inesperado en pantalla
    Entonces no debe mostrarse mensaje de error inesperado