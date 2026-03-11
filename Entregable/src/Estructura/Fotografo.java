package Estructura;

public class Fotografo extends Persona {

    private String especialidad;
    private int aniosExperiencia;

    public Fotografo(String nombre, String identificacion, String contacto,
                     String especialidad, int aniosExperiencia) {
        super(nombre, identificacion, contacto);
        setEspecialidad(especialidad);
        setAniosExperiencia(aniosExperiencia);
    }

    public String getEspecialidad() {
        return especialidad; }
    public int getAniosExperiencia() {
        return aniosExperiencia; }

    public void setEspecialidad(String especialidad) {

        this.especialidad = validarTexto(especialidad, "especialidad");
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        if (aniosExperiencia < 0) {
            throw new ValorInvalidoException("Años de experiencia no puede ser negativo.");
        }
        this.aniosExperiencia = aniosExperiencia;
    }

    @Override
    public String mostrarInformacion() {
        return "Fotógrafo\n" +
                "Nombre: " + nombre + "\n" +
                "Identificación: " + identificacion + "\n" +
                "Contacto: " + contacto + "\n" +
                "Especialidad: " + especialidad + "\n" +
                "Años de experiencia: " + aniosExperiencia;
    }
}
