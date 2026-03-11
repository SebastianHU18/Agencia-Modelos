package Estructura;

public abstract class Evento {
    private String nombreEvento;
    private String fecha;
    private Lugar lugar;
    private Modelo[] modelosParticipantes;
    private Fotografo[] fotografosAsignados;
    private int cantidadModelos;
    private int cantidadFotografos;
    private TipoEvento tipo;

    public Evento(String nombreEvento, String fecha, Lugar lugar, TipoEvento tipo, int maxModelos, int maxFotografos) {
        this.nombreEvento = nombreEvento;
        this.fecha = fecha;
        this.lugar = lugar;
        this.tipo = tipo;

        modelosParticipantes = new Modelo[maxModelos];
        fotografosAsignados = new Fotografo[maxFotografos];

        cantidadModelos = 0;
        cantidadFotografos = 0;
    }

    public String getNombreEvento() {
        return nombreEvento;
    }

    public String getFecha() {
        return fecha;
    }

    public Lugar getLugar() {
        return lugar;
    }

    public TipoEvento tipoEvento() {
        return tipo;
    }

    protected void mostrarInformacion() { // la puede usar evento y sus sus subclases, por eso es protected

        System.out.println("Nombre del evento: " + nombreEvento);
        System.out.println("Fecha: " + fecha);
        System.out.println("Tipo: " + tipoEvento());
        System.out.println("Lugar: " + lugar);
        System.out.println("Modelos participantes:");
        if (cantidadModelos == 0) {
            System.out.println("No hay modelos asignados.");
        } else {
            for (int i = 0; i < cantidadModelos; i++) {
                System.out.println(modelosParticipantes[i] + "\n");
            }
        }

        System.out.println("Fotografos asignados:");
        if (cantidadFotografos == 0) {
            System.out.println("No hay fotógrafos asignados.");
        } else {
            for (int i = 0; i < cantidadFotografos; i++) {
                System.out.println(fotografosAsignados[i] + "\n");
            }
        }

    }
    public int getMaxModelos() {
        return modelosParticipantes.length;
    }

    public int getMaxFotografos() {
        return fotografosAsignados.length;
    }

    public abstract void mostrarDetalles();
}