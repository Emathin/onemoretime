package com.tallerwebi.presentacion;

import com.tallerwebi.dominio.ServicioProducto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/productos")
public class ControladorProducto {

    private ServicioProducto servicioProducto;

    @Autowired
    public void ControladorProducto(ServicioProducto servicioProducto){
        this.servicioProducto = servicioProducto;
    }

    @GetMapping("/stock/mayor-a/{valor}")
    public ModelAndView mostrarProductosConStockMayorA(@PathVariable("valor") Integer stock) {
        ModelAndView mav = new ModelAndView("productosLista");
        mav.addObject("productos", servicioProducto.obtenerProductosConStockMayorA(stock));
        mav.addObject("valor",stock);
        return mav;
    }
}
