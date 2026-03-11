package Estructura;

public abstract class Persona {

    protected String nombre;
    protected String identificacion;
    protected String contacto;

    public Persona(String nombre, String identificacion, String contacto) {
        setNombre(nombre);
        setIdentificacion(identificacion);
        setContacto(contacto);
    }
    /* Se usa desde las hijas con super
      Llama setters para que el objeto nazca validado */

    public String getNombre() {
        return nombre; }
    public String getIdentificacion() {
        return identificacion; }
    public String getContacto() {
        return contacto; }

    public void setNombre(String nombre) {

        this.nombre = validarTexto(nombre, "nombre");
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = validarTexto(identificacion, "identificación");
    }

    public void setContacto(String contacto) {

        this.contacto = validarTexto(contacto, "contacto");
    }

    public abstract String mostrarInformacion();

    // Usa polimorfismo para que cada clase hija use el método a su manera.


    protected static String validarTexto(String valor, String campo) {
    // dentro de la misma clase o subclase se puede usar, no necesito crear el objeto para usarlo
    // nombre del campo para mostrar en el mensaje de error
        if (valor == null) {
            throw new CampoInvalidoException("El campo " + campo + " no puede ser null.");
        }
        String t = valor.trim(); // se eliminan espacios al inicio y al final
        if (t.isEmpty()) { // si el texto esta vacio
            throw new CampoInvalidoException("El campo " + campo + " no puede estar vacío.");
        }
        return t;
    }
     /* Centraliza validación para Strings
        trim() evita que "   " pase como válido y quita espacios a los lados */

}