package data;

import model.*;

public class GestorServicios {

    public void muestraServicios(){
        RutaGastronomica ruta1 = new RutaGastronomica("Manjares del sur", 2, 5);
        RutaGastronomica ruta2 = new RutaGastronomica("Tradiciones de Llanquihue", 3, 6);

        PaseoLacustre paseo1 = new PaseoLacustre("Navegando por el lago Llanquihue", 1, "Bote");
        PaseoLacustre paseo2 = new PaseoLacustre("Lago astronómico", 2, "Catamarán");

        ExcursionCultural excursion1 = new ExcursionCultural("Historia del Lago", 1, "Museo del Lago Llanquihue");
        ExcursionCultural excursion2 = new ExcursionCultural("Recorriendo por caminos antiguos", 2, "Sector ferroviario y puente sobre el río Maullín");

        System.out.println(ruta1);
        System.out.println(ruta2);
        System.out.println(paseo1);
        System.out.println(paseo2);
        System.out.println(excursion1);
        System.out.println(excursion2);
    }
}
