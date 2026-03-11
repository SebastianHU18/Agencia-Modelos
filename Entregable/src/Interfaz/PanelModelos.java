package Interfaz;

import Estructura.Agencia;
import Estructura.Modelo;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class PanelModelos extends JPanel {

    private final Agencia agencia;

    private JTextField txtNombre;
    private JTextField txtIdentificacion;
    private JTextField txtContacto;
    private JTextField txtCodigo;
    private JTextField txtEstatura;
    private JComboBox<Modelo.Categoria> cbCategoria;
    private JComboBox<Modelo.Disponibilidad> cbDisponibilidad;
    private JTextArea areaModelos;

    public PanelModelos(Agencia agencia) {
        this.agencia = agencia;

        setLayout(new BorderLayout(18, 18));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(245, 247, 250));

        add(crearPanelFormulario(), BorderLayout.WEST);
        add(crearPanelListado(), BorderLayout.CENTER);

        actualizarAreaModelos();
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
                "Registro de modelos",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                fuenteTitulo,
                new Color(35, 35, 35)
        ));

        JPanel formulario = new JPanel(new GridLayout(8, 2, 12, 12));
        formulario.setBackground(Color.WHITE);
        formulario.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        txtNombre = new JTextField();
        txtIdentificacion = new JTextField();
        txtContacto = new JTextField();
        txtCodigo = new JTextField();
        txtEstatura = new JTextField();

        cbCategoria = new JComboBox<>(Modelo.Categoria.values());
        cbDisponibilidad = new JComboBox<>(Modelo.Disponibilidad.values());

        JLabel lblNombre = new JLabel("Nombre:");
        JLabel lblIdentificacion = new JLabel("Identificación:");
        JLabel lblContacto = new JLabel("Contacto:");
        JLabel lblCodigo = new JLabel("Código modelo:");
        JLabel lblEstatura = new JLabel("Estatura (cm):");
        JLabel lblCategoria = new JLabel("Categoría:");
        JLabel lblDisponibilidad = new JLabel("Disponibilidad:");

        JLabel[] labels = {
                lblNombre, lblIdentificacion, lblContacto, lblCodigo,
                lblEstatura, lblCategoria, lblDisponibilidad
        };

        for (JLabel label : labels) {
            label.setFont(fuenteGeneral);
        }

        JTextField[] campos = {
                txtNombre, txtIdentificacion, txtContacto, txtCodigo, txtEstatura
        };

        for (JTextField campo : campos) {
            campo.setFont(fuenteGeneral);
        }

        cbCategoria.setFont(fuenteGeneral);
        cbDisponibilidad.setFont(fuenteGeneral);

        formulario.add(lblNombre);
        formulario.add(txtNombre);

        formulario.add(lblIdentificacion);
        formulario.add(txtIdentificacion);

        formulario.add(lblContacto);
        formulario.add(txtContacto);

        formulario.add(lblCodigo);
        formulario.add(txtCodigo);

        formulario.add(lblEstatura);
        formulario.add(txtEstatura);

        formulario.add(lblCategoria);
        formulario.add(cbCategoria);

        formulario.add(lblDisponibilidad);
        formulario.add(cbDisponibilidad);

        JButton btnAgregar = new JButton("Agregar modelo");
        JButton btnLimpiar = new JButton("Limpiar");

        btnAgregar.setFont(fuenteBoton);
        btnLimpiar.setFont(fuenteBoton);

        formulario.add(btnAgregar);
        formulario.add(btnLimpiar);

        btnAgregar.addActionListener(e -> agregarModelo());
        btnLimpiar.addActionListener(e -> limpiarCampos());

        contenedor.add(formulario, BorderLayout.NORTH);
        return contenedor;
    }

    private JScrollPane crearPanelListado() {
        Font fuenteTitulo = new Font("Segoe UI", Font.BOLD, 16);

        areaModelos = new JTextArea();
        areaModelos.setEditable(false);
        areaModelos.setFont(new Font("Consolas", Font.PLAIN, 14));
        areaModelos.setMargin(new Insets(12, 12, 12, 12));
        areaModelos.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(areaModelos);
        scroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(205, 210, 215)),
                "Modelos registrados",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                fuenteTitulo,
                new Color(35, 35, 35)
        ));
        scroll.getViewport().setBackground(Color.WHITE);

        return scroll;
    }

    private void actualizarAreaModelos() {
        areaModelos.setText("");

        for (int i = 0; i < agencia.getCantidadModelos(); i++) {
            areaModelos.append(agencia.getModelo(i).mostrarInformacion());
            areaModelos.append("\n--------------------------------------------------\n");
        }
    }

    private void agregarModelo() {
        try {
            String nombre = txtNombre.getText();
            String identificacion = txtIdentificacion.getText();
            String contacto = txtContacto.getText();
            String codigo = txtCodigo.getText();
            double estatura = Double.parseDouble(txtEstatura.getText());

            Modelo.Categoria categoria = (Modelo.Categoria) cbCategoria.getSelectedItem();
            Modelo.Disponibilidad disponibilidad = (Modelo.Disponibilidad) cbDisponibilidad.getSelectedItem();

            Modelo modelo = new Modelo(
                    nombre,
                    identificacion,
                    contacto,
                    codigo,
                    estatura,
                    categoria,
                    disponibilidad
            );

            agencia.agregarModelo(modelo);
            actualizarAreaModelos();

            JOptionPane.showMessageDialog(
                    this,
                    "Modelo agregado correctamente.",
                    "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );

            limpiarCampos();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "La estatura debe ser un número válido.",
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
        txtCodigo.setText("");
        txtEstatura.setText("");
        cbCategoria.setSelectedIndex(0);
        cbDisponibilidad.setSelectedIndex(0);
        txtNombre.requestFocus();
    }
}