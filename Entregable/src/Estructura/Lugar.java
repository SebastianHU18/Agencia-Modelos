package Estructura;

public class Lugar {

    private String nombreLugar;
    private String direccion;
    private String ciudad;
    private int capacidad;
    private TipoLugar tipoLugar;

    public Lugar(String nombreLugar, String direccion, String ciudad, int capacidad, TipoLugar tipoLugar) {
        this.nombreLugar = nombreLugar;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.capacidad = capacidad;
        this.tipoLugar = tipoLugar;
    }

    public String getNombreLugar() {
        return nombreLugar;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public TipoLugar getTipoLugar() {
        return tipoLugar;
    }

    @Override
    public String toString() {
        return "Lugar{" +
                "nombreLugar='" + nombreLugar + '\'' +
                ", direccion='" + direccion + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", capacidad=" + capacidad +
                ", tipoLugar=" + tipoLugar +
                '}';
    }


}
