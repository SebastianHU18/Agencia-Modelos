package Estructura;

public class EventoPublico extends Evento {
    private String capacidad;
    private String patrocinador;

    public EventoPublico(String nombre, String fecha, Lugar lugar, int maxModelos, int maxFotografos, String capacidad, String patrocinador) {
        super(nombre, fecha, lugar, TipoEvento.PUBLICO, maxModelos, maxFotografos);
        this.capacidad=capacidad;
        this.patrocinador=patrocinador;
    }

    public String getCapacidad() {
        return capacidad;
    }

    public String getPatrocinador() {
        return patrocinador;
    }

    @Override
    public void mostrarDetalles() {
        mostrarInformacion();
        System.out.println("Capacidad: " + capacidad);
        System.out.println("Patrocinador: " + patrocinador);
    }
}