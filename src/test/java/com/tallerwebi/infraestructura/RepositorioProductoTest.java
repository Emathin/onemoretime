package com.tallerwebi.infraestructura;

import com.tallerwebi.config.HibernateConfig;
import com.tallerwebi.config.SpringWebConfig;
import com.tallerwebi.dominio.Producto;
import com.tallerwebi.dominio.RepositorioProducto;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {HibernateConfig.class, SpringWebConfig.class})
@WebAppConfiguration
@Transactional
public class RepositorioProductoTest {

    @Autowired
    private RepositorioProducto repositorioProducto;

    @Autowired
    private SessionFactory sessionFactory;

    @Test
    public void queSeObtenganProductosDeStockMayorAUnValorDado(){
        //Preparación
        Producto producto1=new Producto("Mesa",10);
        Producto producto2=new Producto("Silla",5);
        Producto producto3=new Producto("Puerta",15);

        sessionFactory.getCurrentSession().save(producto1);
        sessionFactory.getCurrentSession().save(producto2);
        sessionFactory.getCurrentSession().save(producto3);

        //Ejecución
        List<Producto> listaProductos=repositorioProducto.obtenerProductosConStockMayorA(8);

        //Contrastación
        assertThat(listaProductos, hasSize(2));
        assertTrue(listaProductos.contains(producto1));
        assertTrue(listaProductos.contains(producto3));
    }


    @Test
    public void queSePuedanObtenerProductosBuscadosPorNombre(){
        //Preparación
        Producto producto1=new Producto("Mesa",10);
        Producto producto2=new Producto("Silla",5);
        Producto producto3=new Producto("Puerta",15);

        sessionFactory.getCurrentSession().save(producto1);
        sessionFactory.getCurrentSession().save(producto2);
        sessionFactory.getCurrentSession().save(producto3);

        //Ejecución
        List<Producto> listaProductos=repositorioProducto.obtenerProductosPorNombre("Silla");

        //Contrastación
        assertThat(listaProductos, hasSize(1));
        assertTrue(listaProductos.contains(producto2));
    }

}
