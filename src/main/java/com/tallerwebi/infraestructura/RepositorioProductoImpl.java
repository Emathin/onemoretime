package com.tallerwebi.infraestructura;

import com.tallerwebi.dominio.Producto;
import com.tallerwebi.dominio.RepositorioProducto;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;
@Repository
public class RepositorioProductoImpl implements RepositorioProducto {

    private SessionFactory sessionFactory;

    @Autowired
    public void RepositorioProductoImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }


    @Override
    public List<Producto> obtenerProductosConStockMayorA(Integer stock) {
   final Session session=sessionFactory.getCurrentSession();
   return session.createCriteria(Producto.class)
           .add(Restrictions.gt("stock",stock)).list();
    }

    @Override
    public List<Producto> obtenerProductosPorNombre(String nombre) {
        final Session session=sessionFactory.getCurrentSession();
        return session.createCriteria(Producto.class)
                .add(Restrictions.ilike("nombre",nombre, MatchMode.ANYWHERE)).list();

    }
}
