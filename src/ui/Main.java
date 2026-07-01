package ui;

import data.GestorServicios;
import model.ServicioTuristico;

public class Main {
    public static void main(String[] args) {
        // Iniciamos el objeto GestorServicio que gestiona la lista interna de servicios turísticos
        GestorServicios gestorServicios = new GestorServicios();

        // Cargamos las instancias de Servicio turístico de ejemplo
        gestorServicios.cargaServicios();

        System.out.println();
        System.out.println("==== SERVICIOS TURÍSTICOS ====\n");

        // Recorrer lista y retornar la informacion de cada elemento
        for (ServicioTuristico s : gestorServicios.retornaServicios()){
            System.out.println(s.mostrarInformacion());
        }
    }
}
