package com.tallerwebi.dominio.entidades;

import javax.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Almacen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @ManyToMany
    @JoinTable(name = "almacen_producto",
    joinColumns = {@JoinColumn(name = "fk_almacen")},
    inverseJoinColumns = {@JoinColumn(name = "fk_producto")})
    private Set<Producto> productos = new HashSet<Producto>();

    public void agregarProducto(Producto producto){
        this.productos.add(producto);
        producto.getAlmacenes().add(this);
    }

    public void quitarProducto(Producto producto){
        this.productos.remove(producto);
        producto.getAlmacenes().remove(this);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Set<Producto> getProductos() {
        return productos;
    }

    public void setProductos(Set<Producto> productos) {
        this.productos = productos;
    }
}
