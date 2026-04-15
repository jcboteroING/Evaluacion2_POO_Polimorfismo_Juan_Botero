import modelos.*;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmLogistica extends JFrame {

    private JTable tblEnvios;
    private JPanel pnlEditarEnvio;

    private JTextField txtNumero, txtCliente, txtPeso, txtDistancia;
    private JComboBox<String> cmbTipoEnvio;

    private Envio[] envios = new Envio[100];
    private int contador = 0;

    public FrmLogistica() {
        setSize(700, 400);
        setTitle("Operador Logístico");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Toolbar
        JToolBar tb = new JToolBar();

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.addActionListener(e -> agregarEnvio());
        tb.add(btnAgregar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(e -> quitarEnvio());
        tb.add(btnEliminar);

        add(tb, BorderLayout.NORTH);

        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // Panel edición
        pnlEditarEnvio = new JPanel();
        pnlEditarEnvio.setLayout(null);
        pnlEditarEnvio.setPreferredSize(new Dimension(700, 120));

        txtNumero = new JTextField();
        txtCliente = new JTextField();
        txtPeso = new JTextField();
        txtDistancia = new JTextField();

        cmbTipoEnvio = new JComboBox<>(new String[]{"Terrestre", "Aéreo", "Marítimo"});

        pnlEditarEnvio.add(new JLabel("Número")).setBounds(10, 10, 100, 25);
        pnlEditarEnvio.add(txtNumero).setBounds(110, 10, 100, 25);

        pnlEditarEnvio.add(new JLabel("Cliente")).setBounds(10, 40, 100, 25);
        pnlEditarEnvio.add(txtCliente).setBounds(110, 40, 150, 25);

        pnlEditarEnvio.add(new JLabel("Peso")).setBounds(10, 70, 100, 25);
        pnlEditarEnvio.add(txtPeso).setBounds(110, 70, 100, 25);

        pnlEditarEnvio.add(new JLabel("Tipo")).setBounds(300, 10, 100, 25);
        pnlEditarEnvio.add(cmbTipoEnvio).setBounds(380, 10, 120, 25);

        pnlEditarEnvio.add(new JLabel("Distancia")).setBounds(300, 40, 100, 25);
        pnlEditarEnvio.add(txtDistancia).setBounds(380, 40, 120, 25);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(300, 70, 100, 25);
        btnGuardar.addActionListener(e -> guardarEnvio());
        pnlEditarEnvio.add(btnGuardar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(410, 70, 100, 25);
        btnCancelar.addActionListener(e -> cancelarEnvio());
        pnlEditarEnvio.add(btnCancelar);

        pnlEditarEnvio.setVisible(false);

        // Tabla
        String[] columnas = {"Tipo", "Código", "Cliente", "Peso", "Distancia", "Costo"};
        tblEnvios = new JTable(new DefaultTableModel(columnas, 0));
        JScrollPane scroll = new JScrollPane(tblEnvios);

        panel.add(pnlEditarEnvio);
        panel.add(scroll);

        add(panel, BorderLayout.CENTER);
    }

    public void agregarEnvio() {
        pnlEditarEnvio.setVisible(true);
    }

    public void guardarEnvio() {
        try {
            String codigo = txtNumero.getText();
            String cliente = txtCliente.getText();
            double peso = Double.parseDouble(txtPeso.getText());
            double distancia = Double.parseDouble(txtDistancia.getText());
            String tipo = cmbTipoEnvio.getSelectedItem().toString();

            Envio envio = null;

            // 🔥 POLIMORFISMO
            if (tipo.equals("Terrestre")) {
                envio = new EnvioTerrestre(codigo, cliente, peso, distancia);
            } else if (tipo.equals("Aéreo")) {
                envio = new EnvioAereo(codigo, cliente, peso, distancia);
            } else {
                envio = new EnvioMaritimo(codigo, cliente, peso, distancia);
            }

            // Guardar en arreglo
            envios[contador++] = envio;

            // Agregar a tabla
            DefaultTableModel modelo = (DefaultTableModel) tblEnvios.getModel();
            modelo.addRow(new Object[]{
                tipo,
                envio.getCodigo(),
                envio.getCliente(),
                envio.getPeso(),
                envio.getDistancia(),
                envio.calcularTarifa()
            });

            pnlEditarEnvio.setVisible(false);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error en datos");
        }
    }

    public void quitarEnvio() {
        int fila = tblEnvios.getSelectedRow();

        if (fila >= 0) {
            DefaultTableModel modelo = (DefaultTableModel) tblEnvios.getModel();
            modelo.removeRow(fila);

            for (int i = fila; i < contador - 1; i++) {
                envios[i] = envios[i + 1];
            }
            contador--;
        }
    }

    public void cancelarEnvio() {
        pnlEditarEnvio.setVisible(false);
    }
}
