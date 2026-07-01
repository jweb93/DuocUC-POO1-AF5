package model;

/**
 * Representa un Servicio Turístico de tipo Ruta Gsatronómica.
 */
public class RutaGastronomica extends ServicioTuristico{
    private int numeroDeParadas;

    public RutaGastronomica(String nombre, int duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras);
        this.numeroDeParadas = numeroDeParadas;
    }

    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;
    }

    @Override
    public String toString() {
        return super.toString() + ": Ruta Gastronómica con " + numeroDeParadas + " paradas";
    }

    @Override
    public String mostrarInformacion(){
        return "🍕 " + super.toString() + ": Ruta Gastronómica con " + numeroDeParadas + " paradas";
    }
}
