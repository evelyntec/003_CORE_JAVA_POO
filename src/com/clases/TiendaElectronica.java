package com.clases;

import java.util.ArrayList;

public class TiendaElectronica {
    private ArrayList<ProductoElectrodomestico> listaDeProductos;

    public TiendaElectronica() {
        this.listaDeProductos = new ArrayList<>();
    }

    public void agregarProducto(ProductoElectrodomestico producto) {
        this.listaDeProductos.add(producto);
        System.out.println("Se agrego al inventario: " + producto.getNombre());
    }

    public void mostrarProductos() {
        System.out.println("\n=== INVENTARIO DE LA TIENDA ===");
        for (ProductoElectrodomestico producto : listaDeProductos) {
            producto.mostrarInformacion();
        }
        System.out.println("===============================\n");
    }

    public ProductoElectrodomestico buscarProducto(String nombre) {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        System.out.println("El producto " + nombre + " no existe en la tienda.");
        return null;
    }

    public void realizarVenta(String nombre) {
        ProductoElectrodomestico producto = buscarProducto(nombre);
        
        if (producto != null) {
            if (producto.getCantidadDisponible() > 0) {
                producto.setCantidadDisponible(producto.getCantidadDisponible() - 1);
                System.out.println("Venta exitosa: " + producto.getNombre() + ". Stock restante: " + producto.getCantidadDisponible());
            } else {
                System.out.println("Venta fallida: Producto agotado (" + producto.getNombre() + ")");
            }
        }
    }
}
