package com.tallerwebi.dominio;

import com.tallerwebi.dominio.entidades.Orden;

public interface RepositorioOrden {

    void guardar(Orden orden);

    Orden buscarPorId(Long id);

    Boolean crearOrden(Orden orden);
}
