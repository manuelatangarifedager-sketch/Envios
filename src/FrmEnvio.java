import java.awt.BorderLayout;
import javax.swing.*;

import modelos.TipoEnvio;
import servicios.EnvioServicio;

public class FrmEnvio extends JFrame {

    private JTable tbl;
    private JTextField txtCodigo, txtCliente, txtPeso, txtDistancia;
    private JComboBox cmbTipo;

    public FrmEnvio() {

        setTitle("Operador Logístico");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel pnl = new JPanel(null);

        JLabel lblCodigo = new JLabel("Número");
        lblCodigo.setBounds(10, 10, 80, 25);
        pnl.add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(100, 10, 100, 25);
        pnl.add(txtCodigo);

        JLabel lblTipo = new JLabel("Tipo");
        lblTipo.setBounds(220, 10, 80, 25);
        pnl.add(lblTipo);

        cmbTipo = new JComboBox(TipoEnvio.values());
        cmbTipo.setBounds(300, 10, 120, 25);
        pnl.add(cmbTipo);

        JLabel lblCliente = new JLabel("Cliente");
        lblCliente.setBounds(10, 40, 80, 25);
        pnl.add(lblCliente);

        txtCliente = new JTextField();
        txtCliente.setBounds(100, 40, 150, 25);
        pnl.add(txtCliente);

        JLabel lblDistancia = new JLabel("Distancia en Km");
        lblDistancia.setBounds(260, 40, 120, 25);
        pnl.add(lblDistancia);

        txtDistancia = new JTextField();
        txtDistancia.setBounds(380, 40, 120, 25);
        pnl.add(txtDistancia);


        JLabel lblPeso = new JLabel("Peso");
        lblPeso.setBounds(10, 70, 80, 25);
        pnl.add(lblPeso);

        txtPeso = new JTextField();
        txtPeso.setBounds(100, 70, 100, 25);
        pnl.add(txtPeso);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(220, 70, 100, 25);
        pnl.add(btnGuardar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(330, 70, 100, 25);
        pnl.add(btnCancelar);

        tbl = new JTable();
        JScrollPane sp = new JScrollPane(tbl);
        sp.setBounds(10, 110, 560, 230);
        pnl.add(sp);

        add(pnl, BorderLayout.CENTER);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(440, 70, 100, 25);
        pnl.add(btnEliminar);

        EnvioServicio.mostrar(tbl);

        btnGuardar.addActionListener(e -> {
            EnvioServicio.agregar(
                (TipoEnvio) cmbTipo.getSelectedItem(),
                txtCodigo.getText(),
                txtCliente.getText(),
                Double.parseDouble(txtPeso.getText()),
                Double.parseDouble(txtDistancia.getText())
            );
            EnvioServicio.mostrar(tbl);
        });

        btnCancelar.addActionListener(e -> {
            txtCodigo.setText("");
            txtCliente.setText("");
            txtPeso.setText("");
            txtDistancia.setText("");
        });

        btnEliminar.addActionListener(e -> {
            if (tbl.getSelectedRow() >= 0) {
            if (EnvioServicio.eliminar(tbl.getSelectedRow())) {
            EnvioServicio.mostrar(tbl);
        }
            } else {
            JOptionPane.showMessageDialog(null, "Seleccione un envío");
            }
        });
    }
}