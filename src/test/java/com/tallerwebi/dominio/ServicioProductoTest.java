package com.tallerwebi.dominio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ServicioProductoTest {

    @Mock
    private RepositorioProducto repositorioProducto;

    @InjectMocks
    private ServicioProductoImpl servicioProducto;


    @Test
    public void queElServicioLlameAlRepositorioYSeObtenganProductosDeStockMayorAUnValorDado(){

        //Preparación
        Producto producto1=new Producto("Mesa",5);
        Producto producto2=new Producto("Silla",10);
        Producto producto3=new Producto("Puerta",15);

        List<Producto> listaProductos= new ArrayList<>();

        listaProductos.add(producto1);
        listaProductos.add(producto2);
        listaProductos.add(producto3);

        when(repositorioProducto.obtenerProductosConStockMayorA(8)).thenReturn(listaProductos);
        //Ejecución
        List<Producto> listaEsperada=servicioProducto.obtenerProductosConStockMayorA(8);
        //Contrastación
        assertThat(listaEsperada, equalTo(listaProductos));
        assertThat(listaEsperada.contains(producto2), equalTo(true));
        assertThat(listaEsperada.contains(producto3), equalTo(true));
        verify(repositorioProducto, times(1)).obtenerProductosConStockMayorA(8);
    }

}
