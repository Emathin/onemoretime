package com.tallerwebi.dominio;

import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class ServicioProductoImpl implements ServicioProducto {

    private RepositorioProducto repositorioProducto;

    public ServicioProductoImpl(RepositorioProducto repositorioProducto) {
        this.repositorioProducto = repositorioProducto;
    }

    @Override
    public List<Producto> obtenerProductosConStockMayorA(Integer stock) {
        return repositorioProducto.obtenerProductosConStockMayorA(stock);
    }
}
