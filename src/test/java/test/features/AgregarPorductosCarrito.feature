Feature: Incluir dos productos al carrito de compras
  yo como usuario : quiero realizar la compra de dos productos

  @CarritoDeCompras @Regresion
  Scenario: Yo como usuario quiero agregar dos productos al carrito
  Given que ingreso a la url de E-commerce
  When me autentico con el usuario y contraseña
  And agrego los productos Sauce Labs Backpack y Sauce Labs Bolt T-Shirt al carrito
  And voy al carrito de compras
  Then verifico que aparecen exactamente 2 productos en el carrito
