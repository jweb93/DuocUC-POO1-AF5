package data;

import model.*;

import java.util.ArrayList;
import java.util.List;

public class GestorServicios {

    private List<ServicioTuristico> servicios = new ArrayList<>();

    // Este metodo poblará la lista polimórfica con instancias inventadas
    public void cargaServicios(){

        ServicioTuristico servicio1 = new ServicioTuristico("Reconociendo flora y fauna en la plaza de armas de Llanquihue", 1);
        ServicioTuristico servicio2 = new ServicioTuristico("Apreciación histórica al rededor de la plaza de armas de Llanquihue", 2);

        RutaGastronomica ruta1 = new RutaGastronomica("Manjares del sur", 2, 5);
        RutaGastronomica ruta2 = new RutaGastronomica("Tradiciones de Llanquihue", 3, 6);

        PaseoLacustre paseo1 = new PaseoLacustre("Navegando por el lago Llanquihue", 1, "Bote");
        PaseoLacustre paseo2 = new PaseoLacustre("Lago astronómico", 2, "Catamarán");

        ExcursionCultural excursion1 = new ExcursionCultural("Historia del Lago", 1, "Museo del Lago Llanquihue");
        ExcursionCultural excursion2 = new ExcursionCultural("Recorriendo por caminos antiguos", 2, "Sector ferroviario y puente sobre el río Maullín");

        // Agregamos los objetos a la colección polimórfica de Servicios Turísticos
        servicios.add(servicio1);
        servicios.add(servicio2);
        servicios.add(ruta1);
        servicios.add(ruta2);
        servicios.add(paseo1);
        servicios.add(paseo2);
        servicios.add(excursion1);
        servicios.add(excursion2);
    }

    public List<ServicioTuristico> retornaServicios(){
        return servicios;
    }
}
