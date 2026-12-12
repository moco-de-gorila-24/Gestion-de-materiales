package Paneles;

import control.Navegador;
import dtos.DetallePedidoDTO;
import dtos.MaterialDTO;
import dtos.PedidoDTO;
import excepciones.NegocioException;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicComboBoxUI;

public class PanelVerificarCondiciones extends JPanel {
    private final Navegador navegador;
    private static PedidoDTO pedido;
    private static MaterialDTO materialDTO;

    private static final Color FONDO = new Color(0x73, 0x73, 0x73);
    private static final Color TEXTO = new Color(0x1E, 0x1E, 0x1E);
    private static final Color VERDE = new Color(0x8C, 0xB9, 0x8F);
    private static final Color VERDE_BORDE = new Color(0x4F, 0x8A, 0x55);

    private final JComboBox<String> cmbMotivo = new JComboBox<>(new String[]{
             "Material dañado", "Material equivocado", "Cantidad incorrecta"
    });
    private final JTextField txtCondicion = new JTextField();
    private final JTextField txtCantidad = new JTextField();
    private final JButton btnRegresar = crearBoton("regresar", TEXTO, Color.WHITE, TEXTO);
    private final JButton btnConfirmar = crearBoton("confirmar", VERDE, TEXTO, VERDE_BORDE);


    public PanelVerificarCondiciones(Navegador navegador) {
        this.navegador = navegador;
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(0, 20));
        setBackground(FONDO);
        setBorder(BorderFactory.createEmptyBorder(20, 40, 25, 40));
        setPreferredSize(new Dimension(750, 480));

        JLabel lblTitulo = new JLabel("Verificar condiciones", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 40));
        lblTitulo.setForeground(TEXTO);
        add(lblTitulo, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 10, 15, 10);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(crearEtiqueta("motivo de devolucion"), gbc);

        configurarCombo();
        gbc.gridx = 1;
        form.add(cmbMotivo, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(crearEtiqueta("Condicion del material"), gbc);

        txtCondicion.setFont(new Font("SansSerif", Font.PLAIN, 18));
        txtCondicion.setPreferredSize(new Dimension(280, 38));
        txtCondicion.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
        gbc.gridx = 1;
        form.add(txtCondicion, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        form.add(crearEtiqueta("Cantidad a devolver"), gbc);

        txtCantidad.setFont(new Font("SansSerif", Font.PLAIN, 18));
        txtCantidad.setPreferredSize(new Dimension(280, 38));
        txtCantidad.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
        gbc.gridx = 1;
        form.add(txtCantidad, gbc);

        JPanel centro = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 30));
        centro.setOpaque(false);
        centro.add(form);
        add(centro, BorderLayout.CENTER);

        JPanel sur = new JPanel(new BorderLayout());
        sur.setOpaque(false);
        sur.add(btnRegresar, BorderLayout.WEST);
        sur.add(btnConfirmar, BorderLayout.EAST);
        add(sur, BorderLayout.SOUTH);

        btnRegresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                navegador.mostrarPanelMaterialesDevolver();
            }
        });

        btnConfirmar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    if(txtCantidad.getText().isEmpty() || txtCondicion.getText().isEmpty()){
                        JOptionPane.showMessageDialog(null, "Ambos campos son obligatorios", "campos", JOptionPane.INFORMATION_MESSAGE);
                        return;
                    }
                    String motivo = cmbMotivo.getSelectedItem().toString();
                    if (!navegador.devolverMaterial(pedido, materialDTO, motivo, txtCondicion.getText(), Integer.parseInt(txtCantidad.getText()))) {
                        JOptionPane.showMessageDialog(null, "Su devolucion fue aceptada pero se mandara a mermas", "", JOptionPane.INFORMATION_MESSAGE);
                        txtCantidad.setText("");
                        txtCondicion.setText("");
                    }
                    else {
                        JOptionPane.showMessageDialog(null, "Su devolucion se realizo con exito", "", JOptionPane.INFORMATION_MESSAGE);
                        txtCantidad.setText("");
                        txtCondicion.setText("");
                    }
                    txtCondicion.setText("");

                }
                catch(NumberFormatException n){
                    JOptionPane.showMessageDialog(null, "En el apartado de cantidad debe ingresar numeros enteros y en condicion una condicion valida como 'intacto' o 'sellado' ", "campos", JOptionPane.ERROR_MESSAGE);
                }
                catch(NegocioException ne){
                    JOptionPane.showMessageDialog(null, ne.getMessage(), "No se pudo realizar la devolucion", JOptionPane.ERROR_MESSAGE);
                }
            }
        });


    }

    private void configurarCombo() {
        cmbMotivo.setOpaque(false);
        cmbMotivo.setUI(new BasicComboBoxUI());
        cmbMotivo.setBackground(Color.BLACK);
        cmbMotivo.setForeground(Color.WHITE);
        cmbMotivo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        cmbMotivo.setPreferredSize(new Dimension(180, 28));
        cmbMotivo.setBorder(BorderFactory.createLineBorder(TEXTO));
        cmbMotivo.setFocusable(false);
        cmbMotivo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setBackground(isSelected ? new Color(0x4A, 0x4A, 0x4A) : TEXTO);
                setForeground(Color.WHITE);
                setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
                return this;
            }
        });
    }

    private static JLabel crearEtiqueta(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 24));
        lbl.setForeground(TEXTO);
        return lbl;
    }

    private static JButton crearBoton(String texto, Color fondo, Color colorTexto, Color borde) {
        JButton boton = new JButton(texto);
        boton.setUI(new BasicButtonUI()); // respeta colores en cualquier Look and Feel
        boton.setBackground(fondo);
        boton.setForeground(colorTexto);
        boton.setFont(new Font("SansSerif", Font.PLAIN, 16));
        boton.setOpaque(true);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createLineBorder(borde));
        boton.setPreferredSize(new Dimension(150, 40));
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return boton;
    }

    public String getCantidadTexto() {
        return txtCantidad.getText().trim();
    }

    public int getCantidad() {
        String texto = txtCantidad.getText().trim();
        if (!texto.matches("\\d{1,9}")) {
            return -1;
        }
        return Integer.parseInt(texto);
    }

    public String getMotivo() {
        return cmbMotivo.getSelectedIndex() == 0 ? null : (String) cmbMotivo.getSelectedItem();
    }

    public PedidoDTO getPedido() {
        return pedido;
    }

    public void setDetalle(PedidoDTO pedidoDTO) {
        this.pedido = pedidoDTO;
    }

    public static void setMaterialDTO(MaterialDTO materialDTO) {
        PanelVerificarCondiciones.materialDTO = materialDTO;
    }

    public static MaterialDTO getMaterialDTO() {
        return materialDTO;
    }

    public String getCondicion() {
        return txtCondicion.getText().trim();
    }

    public JComboBox<String> getCmbMotivo() {
        return cmbMotivo;
    }

    public JButton getBtnRegresar() {
        return btnRegresar;
    }

    public JButton getBtnConfirmar() {
        return btnConfirmar;
    }

}