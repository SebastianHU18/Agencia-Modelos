package Interfaz;

import Estructura.Agencia;
import Estructura.Evento;
import Estructura.EventoPrivado;
import Estructura.EventoPublico;
import Estructura.Lugar;
import Estructura.TipoEvento;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class PanelEventos extends JPanel {

    private final Agencia agencia;

    private JTextField txtNombreEvento;
    private JTextField txtFecha;
    private JComboBox<String> cbLugar;
    private JComboBox<TipoEvento> cbTipoEvento;
    private JTextField txtMaxModelos;
    private JTextField txtMaxFotografos;
    private JTextArea areaEventos;

    private JTextField txtCliente;
    private JTextField txtConfidencialidad;
    private JTextField txtCapacidad;
    private JTextField txtPatrocinador;

    private JLabel lblCapacidad;
    private JLabel lblPatrocinador;
    private JLabel lblCliente;
    private JLabel lblConfidencialidad;

    public PanelEventos(Agencia agencia) {
        this.agencia = agencia;

        setLayout(new BorderLayout(18, 18));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(245, 247, 250));

        add(crearPanelFormulario(), BorderLayout.WEST);
        add(crearPanelListado(), BorderLayout.CENTER);

        actualizarComboLugares();
        actualizarAreaEventos();
        actualizarCamposEvento();
    }

    private JPanel crearPanelFormulario() {

        Font fuenteGeneral = new Font("Segoe UI", Font.PLAIN, 15);
        Font fuenteTitulo = new Font("Segoe UI", Font.BOLD, 16);
        Font fuenteBoton = new Font("Segoe UI", Font.BOLD, 14);

        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setPreferredSize(new Dimension(420, 0));
        contenedor.setBackground(Color.WHITE);

        contenedor.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(205, 210, 215)),
                "Registro de eventos",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                fuenteTitulo,
                new Color(35, 35, 35)
        ));

        JPanel formulario = new JPanel(new GridLayout(7, 2, 12, 12));
        formulario.setBackground(Color.WHITE);
        formulario.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        txtNombreEvento = new JTextField();
        txtFecha = new JTextField();
        cbLugar = new JComboBox<>();
        cbTipoEvento = new JComboBox<>(TipoEvento.values());
        txtMaxModelos = new JTextField();
        txtMaxFotografos = new JTextField();

        txtCliente = new JTextField();
        txtConfidencialidad = new JTextField();
        txtCapacidad = new JTextField();
        txtPatrocinador = new JTextField();

        cbTipoEvento.addActionListener(e -> actualizarCamposEvento());

        JLabel lblNombre = new JLabel("Nombre del evento:");
        JLabel lblFecha = new JLabel("Fecha:");
        JLabel lblLugar = new JLabel("Lugar:");
        JLabel lblTipo = new JLabel("Tipo de evento:");
        JLabel lblMaxModelos = new JLabel("Máx. modelos:");
        JLabel lblMaxFotografos = new JLabel("Máx. fotógrafos:");

        lblCapacidad = new JLabel("Capacidad:");
        lblPatrocinador = new JLabel("Patrocinador:");
        lblCliente = new JLabel("Cliente:");
        lblConfidencialidad = new JLabel("Confidencialidad:");

        JLabel[] labels = {
                lblNombre, lblFecha, lblLugar, lblTipo, lblMaxModelos, lblMaxFotografos,
                lblCapacidad, lblPatrocinador, lblCliente, lblConfidencialidad
        };

        for (JLabel label : labels) {
            label.setFont(fuenteGeneral);
        }

        JTextField[] campos = {
                txtNombreEvento, txtFecha, txtMaxModelos, txtMaxFotografos,
                txtCapacidad, txtPatrocinador, txtCliente, txtConfidencialidad
        };

        for (JTextField campo : campos) {
            campo.setFont(fuenteGeneral);
        }

        cbLugar.setFont(fuenteGeneral);
        cbTipoEvento.setFont(fuenteGeneral);

        formulario.add(lblNombre);
        formulario.add(txtNombreEvento);

        formulario.add(lblFecha);
        formulario.add(txtFecha);

        formulario.add(lblLugar);
        formulario.add(cbLugar);

        formulario.add(lblTipo);
        formulario.add(cbTipoEvento);

        formulario.add(lblMaxModelos);
        formulario.add(txtMaxModelos);

        formulario.add(lblMaxFotografos);
        formulario.add(txtMaxFotografos);

        formulario.add(lblCapacidad);
        formulario.add(txtCapacidad);

        formulario.add(lblPatrocinador);
        formulario.add(txtPatrocinador);

        formulario.add(lblCliente);
        formulario.add(txtCliente);

        formulario.add(lblConfidencialidad);
        formulario.add(txtConfidencialidad);

        JButton btnAgregar = new JButton("Agregar evento");
        JButton btnLimpiar = new JButton("Limpiar");

        btnAgregar.setFont(fuenteBoton);
        btnLimpiar.setFont(fuenteBoton);

        formulario.add(btnAgregar);
        formulario.add(btnLimpiar);

        btnAgregar.addActionListener(e -> agregarEvento());
        btnLimpiar.addActionListener(e -> limpiarCampos());

        contenedor.add(formulario, BorderLayout.NORTH);

        return contenedor;
    }

    private JScrollPane crearPanelListado() {

        Font fuenteTitulo = new Font("Segoe UI", Font.BOLD, 16);

        areaEventos = new JTextArea();
        areaEventos.setEditable(false);
        areaEventos.setFont(new Font("Consolas", Font.PLAIN, 14));
        areaEventos.setMargin(new Insets(12, 12, 12, 12));
        areaEventos.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(areaEventos);

        scroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(205, 210, 215)),
                "Eventos registrados",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                fuenteTitulo,
                new Color(35, 35, 35)
        ));

        scroll.getViewport().setBackground(Color.WHITE);

        return scroll;
    }

    private void actualizarCamposEvento() {

        TipoEvento tipo = (TipoEvento) cbTipoEvento.getSelectedItem();

        if (tipo == TipoEvento.PUBLICO) {

            txtCapacidad.setEnabled(true);
            txtPatrocinador.setEnabled(true);

            txtCliente.setEnabled(false);
            txtConfidencialidad.setEnabled(false);

            txtCliente.setText("");
            txtConfidencialidad.setText("");

        } else {

            txtCapacidad.setEnabled(false);
            txtPatrocinador.setEnabled(false);

            txtCliente.setEnabled(true);
            txtConfidencialidad.setEnabled(true);

            txtCapacidad.setText("");
            txtPatrocinador.setText("");
        }
    }

    public void refrescarLugares() {

        String lugarSeleccionado = (String) cbLugar.getSelectedItem();

        actualizarComboLugares();

        if (lugarSeleccionado != null) {
            cbLugar.setSelectedItem(lugarSeleccionado);
        }

        if (cbLugar.getSelectedItem() == null && cbLugar.getItemCount() > 0) {
            cbLugar.setSelectedIndex(0);
        }
    }

    private void actualizarComboLugares() {

        cbLugar.removeAllItems();

        for (int i = 0; i < agencia.getCantidadLugares(); i++) {
            cbLugar.addItem(agencia.getLugar(i).getNombreLugar());
        }
    }

    private void actualizarAreaEventos() {

        areaEventos.setText("");

        for (int i = 0; i < agencia.getCantidadEventos(); i++) {

            Evento evento = agencia.getEvento(i);

            areaEventos.append(formatearEvento(evento));
            areaEventos.append("\n--------------------------------------------------\n");
        }
    }

    private String formatearEvento(Evento evento) {

        String info = "Evento\n" +
                "Nombre del evento: " + evento.getNombreEvento() + "\n" +
                "Fecha: " + evento.getFecha() + "\n" +
                "Lugar: " + evento.getLugar().getNombreLugar() + "\n" +
                "Tipo de evento: " + evento.tipoEvento() + "\n" +
                "Máx. modelos: " + evento.getMaxModelos() + "\n" +
                "Máx. fotógrafos: " + evento.getMaxFotografos() + "\n";

        if (evento instanceof EventoPublico ep) {

            info += "Capacidad: " + ep.getCapacidad() + "\n";
            info += "Patrocinador: " + ep.getPatrocinador() + "\n";

        } else if (evento instanceof EventoPrivado ep) {

            info += "Cliente: " + ep.getCliente() + "\n";
            info += "Confidencialidad: " + ep.getConfidencialidad() + "\n";
        }

        return info;
    }

    private Lugar buscarLugarPorNombre(String nombreLugar) {

        for (int i = 0; i < agencia.getCantidadLugares(); i++) {

            Lugar lugar = agencia.getLugar(i);

            if (lugar.getNombreLugar().equals(nombreLugar)) {
                return lugar;
            }
        }

        return null;
    }

    private void agregarEvento() {

        try {

            String nombreEvento = txtNombreEvento.getText();
            String fecha = txtFecha.getText();
            String nombreLugar = (String) cbLugar.getSelectedItem();
            TipoEvento tipoEvento = (TipoEvento) cbTipoEvento.getSelectedItem();

            int maxModelos = Integer.parseInt(txtMaxModelos.getText());
            int maxFotografos = Integer.parseInt(txtMaxFotografos.getText());

            String cliente = txtCliente.getText();
            String confidencialidad = txtConfidencialidad.getText();
            String capacidad = txtCapacidad.getText();
            String patrocinador = txtPatrocinador.getText();

            if (nombreLugar == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Debes registrar al menos un lugar antes de crear un evento.",
                        "Sin lugares disponibles",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            Lugar lugarSeleccionado = buscarLugarPorNombre(nombreLugar);

            Evento evento;

            if (tipoEvento == TipoEvento.PRIVADO) {

                evento = new EventoPrivado(
                        nombreEvento,
                        fecha,
                        lugarSeleccionado,
                        maxModelos,
                        maxFotografos,
                        cliente,
                        confidencialidad
                );

            } else {

                evento = new EventoPublico(
                        nombreEvento,
                        fecha,
                        lugarSeleccionado,
                        maxModelos,
                        maxFotografos,
                        capacidad,
                        patrocinador
                );
            }

            agencia.agregarEvento(evento);

            actualizarAreaEventos();

            JOptionPane.showMessageDialog(
                    this,
                    "Evento agregado correctamente.",
                    "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );

            limpiarCampos();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Los máximos de modelos y fotógrafos deben ser números válidos.",
                    "Error de formato",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (RuntimeException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limpiarCampos() {

        txtNombreEvento.setText("");
        txtFecha.setText("");

        refrescarLugares();

        cbTipoEvento.setSelectedIndex(0);

        txtMaxModelos.setText("");
        txtMaxFotografos.setText("");

        txtCliente.setText("");
        txtConfidencialidad.setText("");
        txtCapacidad.setText("");
        txtPatrocinador.setText("");

        txtNombreEvento.requestFocus();
    }
}