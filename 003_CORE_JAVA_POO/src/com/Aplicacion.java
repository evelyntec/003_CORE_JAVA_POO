package com;

import com.clases.*;

public class Aplicacion {
    public static void main(String[] args) {
        TiendaElectronica miTienda = new TiendaElectronica();

        Televisor tv1 = new Televisor("Smart TV Samsung", 350000, 5, 55, "4K UHD");
        Televisor tv2 = new Televisor("LG OLED", 800000, 2, 65, "8K");
        
        ComputadoraPortatil pc1 = new ComputadoraPortatil("MacBook Pro", 1200000, 3, "Apple", 16, "MAC12345");
        ComputadoraPortatil pc2 = new ComputadoraPortatil("Lenovo ThinkPad", 600000, 0, "Lenovo", 8, "LEN987");

        System.out.println("=== AGREGANDO PRODUCTOS ===");
        miTienda.agregarProducto(tv1);
        miTienda.agregarProducto(tv2);
        miTienda.agregarProducto(pc1);
        miTienda.agregarProducto(pc2);

        miTienda.mostrarProductos();

        System.out.println("=== REALIZANDO VENTAS ===");
        miTienda.realizarVenta("Smart TV Samsung");
        miTienda.realizarVenta("MacBook Pro");
        miTienda.realizarVenta("Lenovo ThinkPad");

        miTienda.mostrarProductos();
    }
}