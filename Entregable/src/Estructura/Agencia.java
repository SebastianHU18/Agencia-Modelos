package Estructura;

import java.io.*;

public class Agencia {

    private Modelo[] modelos;
    private Fotografo[] fotografos;
    private Evento[] eventos;
    private Lugar[] lugares;

    private int cantidadModelos;
    private int cantidadFotografos;
    private int cantidadEventos;
    private int cantidadLugares;

    private static final int MAX = 100;

    public Agencia() {

        modelos = new Modelo[MAX];
        fotografos = new Fotografo[MAX];
        eventos = new Evento[MAX];
        lugares = new Lugar[MAX];

        cantidadModelos = 0;
        cantidadFotografos = 0;
        cantidadEventos = 0;
        cantidadLugares = 0;
    }

    // AgregarEntidades

    public void agregarModelo(Modelo m) {

        if (cantidadModelos >= MAX) {
            throw new AgenciaException("No se pueden agregar más modelos");
        }

        modelos[cantidadModelos] = m;
        cantidadModelos++;
    }

    public void agregarFotografo(Fotografo f) {

        if (cantidadFotografos >= MAX) {
            throw new AgenciaException("No se pueden agregar más fotografos");
        }

        fotografos[cantidadFotografos] = f;
        cantidadFotografos++;
    }

    public void agregarLugar(Lugar l) {

        if (cantidadLugares >= MAX) {
            throw new AgenciaException("No se pueden agregar más lugares");
        }

        lugares[cantidadLugares] = l;
        cantidadLugares++;
    }

    public void agregarEvento(Evento e) {

        if (cantidadEventos >= MAX) {
            throw new AgenciaException("No se pueden agregar más eventos");
        }

        eventos[cantidadEventos] = e;
        cantidadEventos++;
    }

    // Guardar Modelos
    // convierte los datos de los objetos a texto
    // los escribe en un archivo.txt
    public void guardarModelos() {

        try {

            BufferedWriter writer = new BufferedWriter(new FileWriter("modelos.txt"));
            // hace la escritura mas eficiente          se crea el archivo si no existe y lo abre para escribir alli
            for (int i = 0; i < cantidadModelos; i++) {

                Modelo m = modelos[i]; // guarda el modelo actual en la clase m

                String linea =
                        m.getNombre() + "," +
                                m.getIdentificacion() + "," +
                                m.getContacto() + "," +
                                m.getCodigoModelo() + "," +
                                m.getEstaturaCm() + "," +
                                m.getCategoria() + "," +
                                m.getDisponibilidad();

                writer.write(linea); // se escribe la linea en el archivo
                writer.newLine(); // hace el salto de linea
            }

            writer.close(); // cierra el archivo, libera memoria, guarda datos

        } catch (IOException e) {
            System.out.println("Error guardando modelos");
        }
    }

   //Cargar MOdelos

    public void cargarModelos() {

        try {

            BufferedReader reader = new BufferedReader(new FileReader("modelos.txt"));

            String linea;

            while ((linea = reader.readLine()) != null) { // leer linea por linea del archivo mientras exista

                String[] datos = linea.split(","); // se borran las comas y se convierte en un arreglo de strings

                // recuperamos los datos del arreglo
                String nombre = datos[0];
                String id = datos[1];
                String contacto = datos[2];
                String codigo = datos[3];

                double estatura = Double.parseDouble(datos[4]); // se convierte la estatura a numero

                Modelo.Categoria categoria =
                        Modelo.Categoria.valueOf(datos[5]); // convertimos la categoria a enum

                Modelo.Disponibilidad disponibilidad =
                        Modelo.Disponibilidad.valueOf(datos[6]); // igual que en la anterior

                Modelo modelo = new Modelo( // reconstruimos el objeto a partir de los datos leidos del archivo
                        nombre,
                        id,
                        contacto,
                        codigo,
                        estatura,
                        categoria,
                        disponibilidad
                );

                agregarModelo(modelo); // agregamos el modelo al sistema
            }

            reader.close(); // cerramos el archivo y evitamos errores

        } catch (IOException e) {
            System.out.println("No se encontraron modelos guardados");
        }
    }

    //Guardar fotografos

    public void guardarFotografos() {

        try {

            BufferedWriter writer = new BufferedWriter(new FileWriter("fotografos.txt"));

            for (int i = 0; i < cantidadFotografos; i++) {

                Fotografo f = fotografos[i];

                String linea =
                        f.getNombre() + "," +
                                f.getIdentificacion() + "," +
                                f.getContacto() + "," +
                                f.getEspecialidad() + "," +
                                f.getAniosExperiencia();

                writer.write(linea);
                writer.newLine();
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error guardando fotografos");
        }
    }


    // Guardar lugares


    public void guardarLugares() {

        try {

            BufferedWriter writer = new BufferedWriter(new FileWriter("lugares.txt"));

            for (int i = 0; i < cantidadLugares; i++) {

                Lugar l = lugares[i];

                String linea =
                        l.getNombreLugar() + "," +
                                l.getDireccion() + "," +
                                l.getCiudad() + "," +
                                l.getCapacidad() + "," +
                                l.getTipoLugar();

                writer.write(linea);
                writer.newLine();
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error guardando lugares");
        }
    }

 //Expulsar un txt

    public void guardarEventos() {

        try {

            BufferedWriter writer = new BufferedWriter(new FileWriter("eventos.txt"));

            for (int i = 0; i < cantidadEventos; i++) {

                Evento e = eventos[i];

                String linea =
                        e.getNombreEvento() + "," +
                                e.getFecha() + "," +
                                e.getLugar().getNombreLugar() + "," +
                                e.tipoEvento();

                writer.write(linea);
                writer.newLine();
            }

            writer.close();

        } catch (IOException ex) {
            System.out.println("Error guardando eventos");
        }
    }

 //guardarTodo

    public void guardarTodo() {
        // cada uno guarda los objetos de su tipo
        guardarModelos();
        guardarFotografos();
        guardarLugares();
        guardarEventos();
    }

    public int getCantidadModelos() {
        return cantidadModelos;
    }

    public Modelo getModelo(int i) {
        return modelos[i];
    }

    public int getCantidadFotografos() {
        return cantidadFotografos;
    }

    public Fotografo getFotografo(int i) {
        return fotografos[i];
    }

    public int getCantidadLugares() {
        return cantidadLugares;
    }

    public Lugar getLugar(int i) {
        return lugares[i];
    }

    public void cargarFotografos() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("fotografos.txt"));
            String linea;

            while ((linea = reader.readLine()) != null) {
                String[] datos = linea.split(",");

                String nombre = datos[0];
                String id = datos[1];
                String contacto = datos[2];
                String especialidad = datos[3];
                int aniosExperiencia = Integer.parseInt(datos[4]);

                Fotografo fotografo = new Fotografo(
                        nombre,
                        id,
                        contacto,
                        especialidad,
                        aniosExperiencia
                );

                agregarFotografo(fotografo);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("No se encontraron fotógrafos guardados");
        }
    }

    public void cargarLugares() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("lugares.txt"));
            String linea;

            while ((linea = reader.readLine()) != null) {
                String[] datos = linea.split(",");

                String nombreLugar = datos[0];
                String direccion = datos[1];
                String ciudad = datos[2];
                int capacidad = Integer.parseInt(datos[3]);
                TipoLugar tipoLugar = TipoLugar.valueOf(datos[4]);

                Lugar lugar = new Lugar(
                        nombreLugar,
                        direccion,
                        ciudad,
                        capacidad,
                        tipoLugar
                );

                agregarLugar(lugar);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("No se encontraron lugares guardados");
        }
    }

    public void cargarTodo() {
        cargarModelos();
        cargarFotografos();
        cargarLugares();
        cargarEventos();
    }

    public int getCantidadEventos() {
        return cantidadEventos;
    }

    public Evento getEvento(int i) {
        return eventos[i];
    }

    public void cargarEventos() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("eventos.txt"));
            String linea;

            while ((linea = reader.readLine()) != null) {
                String[] datos = linea.split(",");

                String nombreEvento = datos[0];
                String fecha = datos[1];
                String nombreLugar = datos[2];
                TipoEvento tipo = TipoEvento.valueOf(datos[3]); // convertir tipo de evento

                Lugar lugarEncontrado = null; // se crea la variable para buscar el lugar

                for (int i = 0; i < cantidadLugares; i++) {
                    if (lugares[i].getNombreLugar().equals(nombreLugar)) { // nombre del lugar en el sistema con nombre de lugar leido del archivo
                        lugarEncontrado = lugares[i];
                        break;
                    }
                }

                if (lugarEncontrado != null) { // si existe
                    Evento evento; // decidir que evento crear

                    if (tipo == TipoEvento.PRIVADO) {
                        String cliente = datos[4];
                        String confidencialidad = datos[5];
                        evento = new EventoPrivado(nombreEvento, fecha, lugarEncontrado, 50, 20, cliente, confidencialidad);
                    } else {
                        String capacidad = datos[4];
                        String patrocinador = datos[5];
                        evento = new EventoPublico(nombreEvento, fecha, lugarEncontrado, 50, 20, capacidad, patrocinador);
                    }
                    agregarEvento(evento); // agregamos el evento al sistema
                }
            }

            reader.close(); // cerramos el archivo

        } catch (IOException e) {
            System.out.println("No se encontraron eventos guardados");
        }
    }
}