package ui;

import data.GestorServicios;

public class Main {
    public static void main(String[] args) {
        GestorServicios gestorServicios = new GestorServicios();
        System.out.println();
        System.out.println("==== SERVICIOS TURÍSTICOS ====\n");
        gestorServicios.muestraServicios();
    }
}
