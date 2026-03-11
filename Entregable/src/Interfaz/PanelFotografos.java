package Interfaz;

import Estructura.Agencia;
import Estructura.Fotografo;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class PanelFotografos extends JPanel {

    private final Agencia agencia;

    private JTextField txtNombre;
    private JTextField txtIdentificacion;
    private JTextField txtContacto;
    private JTextField txtEspecialidad;
    private JTextField txtExperiencia;
    private JTextArea areaFotografos;

    public PanelFotografos(Agencia agencia) {
        this.agencia = agencia;

        setLayout(new BorderLayout(18, 18));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(245, 247, 250));

        add(crearPanelFormulario(), BorderLayout.WEST);
        add(crearPanelListado(), BorderLayout.CENTER);

        actualizarAreaFotografos();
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
                "Registro de fotógrafos",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                fuenteTitulo,
                new Color(35, 35, 35)
        ));

        JPanel formulario = new JPanel(new GridLayout(6, 2, 12, 12));
        formulario.setBackground(Color.WHITE);
        formulario.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        txtNombre = new JTextField();
        txtIdentificacion = new JTextField();
        txtContacto = new JTextField();
        txtEspecialidad = new JTextField();
        txtExperiencia = new JTextField();

        JLabel lblNombre = new JLabel("Nombre:");
        JLabel lblIdentificacion = new JLabel("Identificación:");
        JLabel lblContacto = new JLabel("Contacto:");
        JLabel lblEspecialidad = new JLabel("Especialidad:");
        JLabel lblExperiencia = new JLabel("Años experiencia:");

        JLabel[] labels = {
                lblNombre, lblIdentificacion, lblContacto, lblEspecialidad, lblExperiencia
        };

        for (JLabel label : labels) {
            label.setFont(fuenteGeneral);
        }

        JTextField[] campos = {
                txtNombre, txtIdentificacion, txtContacto, txtEspecialidad, txtExperiencia
        };

        for (JTextField campo : campos) {
            campo.setFont(fuenteGeneral);
        }

        formulario.add(lblNombre);
        formulario.add(txtNombre);

        formulario.add(lblIdentificacion);
        formulario.add(txtIdentificacion);

        formulario.add(lblContacto);
        formulario.add(txtContacto);

        formulario.add(lblEspecialidad);
        formulario.add(txtEspecialidad);

        formulario.add(lblExperiencia);
        formulario.add(txtExperiencia);

        JButton btnAgregar = new JButton("Agregar fotógrafo");
        JButton btnLimpiar = new JButton("Limpiar");

        btnAgregar.setFont(fuenteBoton);
        btnLimpiar.setFont(fuenteBoton);

        formulario.add(btnAgregar);
        formulario.add(btnLimpiar);

        btnAgregar.addActionListener(e -> agregarFotografo());
        btnLimpiar.addActionListener(e -> limpiarCampos());

        contenedor.add(formulario, BorderLayout.NORTH);
        return contenedor;
    }

    private JScrollPane crearPanelListado() {
        Font fuenteTitulo = new Font("Segoe UI", Font.BOLD, 16);

        areaFotografos = new JTextArea();
        areaFotografos.setEditable(false);
        areaFotografos.setFont(new Font("Consolas", Font.PLAIN, 14));
        areaFotografos.setMargin(new Insets(12, 12, 12, 12));
        areaFotografos.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(areaFotografos);
        scroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(205, 210, 215)),
                "Fotógrafos registrados",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                fuenteTitulo,
                new Color(35, 35, 35)
        ));
        scroll.getViewport().setBackground(Color.WHITE);

        return scroll;
    }

    private void actualizarAreaFotografos() {
        areaFotografos.setText("");

        for (int i = 0; i < agencia.getCantidadFotografos(); i++) {
            areaFotografos.append(agencia.getFotografo(i).mostrarInformacion());
            areaFotografos.append("\n--------------------------------------------------\n");
        }
    }

    private void agregarFotografo() {
        try {
            String nombre = txtNombre.getText();
            String identificacion = txtIdentificacion.getText();
            String contacto = txtContacto.getText();
            String especialidad = txtEspecialidad.getText();
            int experiencia = Integer.parseInt(txtExperiencia.getText());

            Fotografo fotografo = new Fotografo(
                    nombre,
                    identificacion,
                    contacto,
                    especialidad,
                    experiencia
            );

            agencia.agregarFotografo(fotografo);
            actualizarAreaFotografos();

            JOptionPane.showMessageDialog(
                    this,
                    "Fotógrafo agregado correctamente.",
                    "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );

            limpiarCampos();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Los años de experiencia deben ser un número válido.",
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
        txtNombre.setText("");
        txtIdentificacion.setText("");
        txtContacto.setText("");
        txtEspecialidad.setText("");
        txtExperiencia.setText("");
        txtNombre.requestFocus();
    }
}