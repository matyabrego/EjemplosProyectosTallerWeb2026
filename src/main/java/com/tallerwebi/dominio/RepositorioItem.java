package com.tallerwebi.dominio;

import com.tallerwebi.dominio.entidades.Item;
import com.tallerwebi.dominio.entidades.Orden;

import java.util.List;

public interface RepositorioItem {

    void guardar(Item item);

    Item buscarPorId(Long id);

    List<Item> ontenerItemsDeOrden(Orden orden);
}
