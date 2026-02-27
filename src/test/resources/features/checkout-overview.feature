#language: es
@overview @regression

  Característica: Checkout - Resumen de compra

  Antecedentes:
    Dado que el usuario se encuentra en la página de login
    Cuando el usuario inicia sesión con credenciales válidas
    Y agrega un producto al carrito
    Y completó información del checkout

      @OVERVIEW-HAPPY-01 @happypath
      Escenario: Validar productos en resumen
      Entonces debe visualizar productos en el resumen

      @OVERVIEW-HAPPY-02 @happypath
      Escenario: Validar subtotal correcto
      Entonces el subtotal debe ser correcto

      @OVERVIEW-HAPPY-03 @happypath
      Escenario: Validar impuesto
      Entonces el impuesto debe ser correcto

      @OVERVIEW-HAPPY-04 @happypath
      Escenario: Validar total final
      Entonces el total final debe ser correcto

      @OVERVIEW-UNHAPPY-01 @unhappypath
      Escenario: Cancelar compra
      Cuando cancela la compra
      Entonces debe volver al inventario

      @OVERVIEW-UNHAPPY-02 @unhappypath
      Escenario: Refrescar página
      Cuando refresca la página de resumen
      Entonces debe visualizar productos en el resumen

