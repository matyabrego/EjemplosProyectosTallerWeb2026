package com.tallerwebi.presentacion;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class ControladorEjemplo {

    @RequestMapping("/ejemplo")
    public ModelAndView irAEjemplo() {

        ModelMap modelo = new ModelMap();

        modelo.put("texto", "hola mundo");

        modelo.put("saludo", "chau mundo");

        return new ModelAndView("miejemplo", modelo);
    }

    @RequestMapping("/segundavista")
    public ModelAndView irASegundaVista() {

        return new ModelAndView("otravista");
    }
}

