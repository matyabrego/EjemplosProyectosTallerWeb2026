package com.tallerwebi.infraestructura;

import com.tallerwebi.dominio.RepositorioItem;
import com.tallerwebi.dominio.entidades.Item;
import com.tallerwebi.dominio.entidades.Orden;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("repositorioItem")
public class RepositorioItemImpl implements RepositorioItem {

    private final SessionFactory sessionFactory;

    @Autowired
    public RepositorioItemImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public void guardar(Item item) {
        this.sessionFactory.getCurrentSession().save(item);
    }

    @Override
    public Item buscarPorId(Long id) {
        return this.sessionFactory.getCurrentSession().get(Item.class, id);
    }

    @Override
    public List<Item> ontenerItemsDeOrden(Orden orden) {

        String hql = "FROM Item WHERE orden = : orden";

        return this.sessionFactory.getCurrentSession()
                .createQuery(hql, Item.class)
                .setParameter("orden", orden)
                .getResultList();
    }
}
