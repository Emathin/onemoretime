package com.tallerwebi.dominio;

import java.util.List;

public interface ServicioProducto {
    List<Producto> obtenerProductosConStockMayorA(Integer stock);
}
