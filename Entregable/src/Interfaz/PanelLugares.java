package Interfaz;

import Estructura.Agencia;
import Estructura.Lugar;
import Estructura.TipoLugar;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class PanelLugares extends JPanel {

    private final Agencia agencia;

    private JTextField txtNombreLugar;
    private JTextField txtDireccion;
    private JTextField txtCiudad;
    private JTextField txtCapacidad;
    private JComboBox<TipoLugar> cbTipoLugar;
    private JTextArea areaLugares;

    public PanelLugares(Agencia agencia) {
        this.agencia = agencia;

        setLayout(new BorderLayout(18, 18));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(245, 247, 250));

        add(crearPanelFormulario(), BorderLayout.WEST);
        add(crearPanelListado(), BorderLayout.CENTER);

        actualizarAreaLugares();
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
                "Registro de lugares",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                fuenteTitulo,
                new Color(35, 35, 35)
        ));

        JPanel formulario = new JPanel(new GridLayout(6, 2, 12, 12));
        formulario.setBackground(Color.WHITE);
        formulario.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        txtNombreLugar = new JTextField();
        txtDireccion = new JTextField();
        txtCiudad = new JTextField();
        txtCapacidad = new JTextField();
        cbTipoLugar = new JComboBox<>(TipoLugar.values());

        JLabel lblNombre = new JLabel("Nombre del lugar:");
        JLabel lblDireccion = new JLabel("Dirección:");
        JLabel lblCiudad = new JLabel("Ciudad:");
        JLabel lblCapacidad = new JLabel("Capacidad:");
        JLabel lblTipo = new JLabel("Tipo de lugar:");

        JLabel[] labels = {lblNombre, lblDireccion, lblCiudad, lblCapacidad, lblTipo};
        for (JLabel label : labels) {
            label.setFont(fuenteGeneral);
        }

        JTextField[] campos = {txtNombreLugar, txtDireccion, txtCiudad, txtCapacidad};
        for (JTextField campo : campos) {
            campo.setFont(fuenteGeneral);
        }

        cbTipoLugar.setFont(fuenteGeneral);

        formulario.add(lblNombre);
        formulario.add(txtNombreLugar);

        formulario.add(lblDireccion);
        formulario.add(txtDireccion);

        formulario.add(lblCiudad);
        formulario.add(txtCiudad);

        formulario.add(lblCapacidad);
        formulario.add(txtCapacidad);

        formulario.add(lblTipo);
        formulario.add(cbTipoLugar);

        JButton btnAgregar = new JButton("Agregar lugar");
        JButton btnLimpiar = new JButton("Limpiar");

        btnAgregar.setFont(fuenteBoton);
        btnLimpiar.setFont(fuenteBoton);

        formulario.add(btnAgregar);
        formulario.add(btnLimpiar);

        btnAgregar.addActionListener(e -> agregarLugar());
        btnLimpiar.addActionListener(e -> limpiarCampos());

        contenedor.add(formulario, BorderLayout.NORTH);
        return contenedor;
    }

    private JScrollPane crearPanelListado() {
        Font fuenteTitulo = new Font("Segoe UI", Font.BOLD, 16);

        areaLugares = new JTextArea();
        areaLugares.setEditable(false);
        areaLugares.setFont(new Font("Consolas", Font.PLAIN, 14));
        areaLugares.setMargin(new Insets(12, 12, 12, 12));
        areaLugares.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(areaLugares);
        scroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(205, 210, 215)),
                "Lugares registrados",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                fuenteTitulo,
                new Color(35, 35, 35)
        ));
        scroll.getViewport().setBackground(Color.WHITE);

        return scroll;
    }

    private void actualizarAreaLugares() {
        areaLugares.setText("");

        for (int i = 0; i < agencia.getCantidadLugares(); i++) {
            Lugar lugar = agencia.getLugar(i);
            areaLugares.append(formatearLugar(lugar));
            areaLugares.append("\n--------------------------------------------------\n");
        }
    }

    private String formatearLugar(Lugar lugar) {
        return "Lugar\n" +
                "Nombre del lugar: " + lugar.getNombreLugar() + "\n" +
                "Dirección: " + lugar.getDireccion() + "\n" +
                "Ciudad: " + lugar.getCiudad() + "\n" +
                "Capacidad: " + lugar.getCapacidad() + "\n" +
                "Tipo de lugar: " + lugar.getTipoLugar();
    }

    private void agregarLugar() {
        try {
            String nombre = txtNombreLugar.getText();
            String direccion = txtDireccion.getText();
            String ciudad = txtCiudad.getText();
            int capacidad = Integer.parseInt(txtCapacidad.getText());
            TipoLugar tipo = (TipoLugar) cbTipoLugar.getSelectedItem();

            Lugar lugar = new Lugar(
                    nombre,
                    direccion,
                    ciudad,
                    capacidad,
                    tipo
            );

            agencia.agregarLugar(lugar);
            actualizarAreaLugares();

            JOptionPane.showMessageDialog(
                    this,
                    "Lugar agregado correctamente.",
                    "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );

            limpiarCampos();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "La capacidad debe ser un número válido.",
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
        txtNombreLugar.setText("");
        txtDireccion.setText("");
        txtCiudad.setText("");
        txtCapacidad.setText("");
        cbTipoLugar.setSelectedIndex(0);
        txtNombreLugar.requestFocus();
    }
}