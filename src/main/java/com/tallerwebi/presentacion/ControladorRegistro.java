package com.tallerwebi.presentacion;

import com.tallerwebi.dominio.ServicioUsuario1;
import com.tallerwebi.dominio.excepcion.UsuarioExistente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class ControladorRegistro {

    ServicioUsuario1 servicioUsuario;

    @Autowired
    public ControladorRegistro(ServicioUsuario1 servicioUsuario) {
        this.servicioUsuario = servicioUsuario;
    }

    public ModelAndView registrar(String email) {

        if(email.isEmpty()) {
            ModelMap model = new ModelMap();
            model.put("error", "El email no puede estar vacio");
            return new ModelAndView("registro", model);
        }
        try{
            servicioUsuario.registrar(email, "");
        }catch (UsuarioExistente e){
        ModelMap model = new ModelMap();
        model.put("error", "El usuario ya existe");
        return new ModelAndView("registro", model);
    }
        return new ModelAndView("redirect:/login");
    }
}
