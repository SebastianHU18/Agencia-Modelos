package Estructura;

public class EventoPrivado extends Evento {
    private String cliente;
    private String confidencialidad;

    public EventoPrivado(String nombre, String fecha, Lugar lugar, int maxModelos, int maxFotografos, String cliente, String confidencialidad) {
        super(nombre, fecha, lugar, TipoEvento.PRIVADO, maxModelos, maxFotografos);
        this.cliente=cliente;
        this.confidencialidad=confidencialidad;
    }

    public String getCliente() {
        return cliente;
    }

    public String getConfidencialidad() {
        return confidencialidad;
    }

    @Override
    public void mostrarDetalles() {
        mostrarInformacion();
        System.out.println("Cliente: " + cliente);
        System.out.println("confidencialidad: " + confidencialidad);
    }
}
