package model;

/**
 * Representa un Servicio Turístico de tipo Excursión Cultural
 */
public class ExcursionCultural extends ServicioTuristico{
    private String lugarHistorico;

    public ExcursionCultural(String nombre, int duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;
    }

    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    @Override
    public String toString() {
        return super.toString() + ": Excursión Cultural en " + lugarHistorico;
    }

    @Override
    public String mostrarInformacion(){
        return "🏔️ " + super.toString() + ": Excursión Cultural en " + lugarHistorico;
    }
}
