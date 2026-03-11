package Estructura;

public class Modelo extends Persona {
    //Clases Enum
    public enum Categoria {
        PASARELA, COMERCIAL, FITNESS, OTRO }
    public enum Disponibilidad {
        DISPONIBLE, NO_DISPONIBLE }

    private String codigoModelo;
    private double estaturaCm;
    private Categoria categoria;
    private Disponibilidad disponibilidad;

    public Modelo(String nombre, String identificacion, String contacto,
                  String codigoModelo, double estaturaCm,
                  Categoria categoria, Disponibilidad disponibilidad) {
        super(nombre, identificacion, contacto);
        setCodigoModelo(codigoModelo);
        setEstaturaCm(estaturaCm);
        setCategoria(categoria);
        setDisponibilidad(disponibilidad);
    }

    public String getCodigoModelo() {
        return codigoModelo; }
    public double getEstaturaCm() {
        return estaturaCm; }
    public Categoria getCategoria() {
        return categoria; }
    public Disponibilidad getDisponibilidad() {
        return disponibilidad; }

    public void setCodigoModelo(String codigoModelo) {
        this.codigoModelo = validarTexto(codigoModelo, "código de modelo");
    }


    public void setEstaturaCm(double estaturaCm) {
        if (estaturaCm <= 0) {
            throw new ValorInvalidoException("La estatura debe ser mayor que 0.");
        }
        this.estaturaCm = estaturaCm;
    }


    public void setCategoria(Categoria categoria) {
        if (categoria == null) {
            throw new CampoInvalidoException("La categoría no puede ser null.");
        }
        this.categoria = categoria;
    }

    public void setDisponibilidad(Disponibilidad disponibilidad) {
        if (disponibilidad == null) {
            throw new CampoInvalidoException("La disponibilidad no puede ser null.");
        }
        this.disponibilidad = disponibilidad;
    }

    public boolean cumplePoliticaEstatura(double estaturaMinimaCm) {
        return this.estaturaCm >= estaturaMinimaCm;
    }

    @Override
    public String mostrarInformacion() {
        return "Modelo\n" +
                "Nombre: " + nombre + "\n" +
                "Identificación: " + identificacion + "\n" +
                "Contacto: " + contacto + "\n" +
                "Código: " + codigoModelo + "\n" +
                "Estatura (cm): " + estaturaCm + "\n" +
                "Categoría: " + categoria + "\n" +
                "Disponibilidad: " + disponibilidad;
    }
}
