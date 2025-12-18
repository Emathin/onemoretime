package com.tallerwebi.dominio;

import java.util.List;

public interface RepositorioProducto {
    List<Producto> obtenerProductosConStockMayorA(Integer stock);

    List<Producto> obtenerProductosPorNombre(String silla);
}
