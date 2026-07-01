package model;

/**
 * Representa un Servicio Turístico de tipo Paseo Lacustre
 */
public class PaseoLacustre extends ServicioTuristico{
    private String tipoEmbarcacion; //bote, catamarán, lancha, etc.

    public PaseoLacustre(String nombre, int duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    @Override
    public String toString() {
        return super.toString() + ": Paseo Lacustre en " + tipoEmbarcacion;
    }

    @Override
    public String mostrarInformacion(){
        return "🚤 " + super.toString() + ": Paseo Lacustre en " + tipoEmbarcacion;
    }
}
