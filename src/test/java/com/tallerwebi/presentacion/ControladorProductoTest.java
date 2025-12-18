package com.tallerwebi.presentacion;

import com.tallerwebi.dominio.Producto;
import com.tallerwebi.dominio.ServicioProducto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ControladorProductoTest {

    @Mock
    private ServicioProducto servicioProducto;

    @InjectMocks
    private ControladorProducto controladorProducto;

    @Test
    public void queSePuedaMostrarLaListaDeProductosConUnStockMayorAUnaCantidadDada(){
        //Preparación
        Producto producto1=new Producto("Mesa",5);
        Producto producto2=new Producto("Silla",10);
        Producto producto3=new Producto("Puerta",15);

        List<Producto> listaProductos= new ArrayList<>();

        listaProductos.add(producto2);
        listaProductos.add(producto3);

        when(servicioProducto.obtenerProductosConStockMayorA(8)).thenReturn(listaProductos);
        //Ejecución
        ModelAndView mav=controladorProducto.mostrarProductosConStockMayorA(8);
        //Validación

        assertThat(mav.getViewName(), equalTo("productosLista"));
        List<Producto> listaEnModelo = (List<Producto>) mav.getModel().get("productos");
        assertThat(listaEnModelo, hasSize(2));
        assertThat(listaEnModelo, equalTo(listaProductos));
        verify(servicioProducto).obtenerProductosConStockMayorA(8);
    }



}
