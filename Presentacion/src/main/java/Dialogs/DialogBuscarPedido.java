package Dialogs;

import control.Navegador;
import dtos.PedidoDTO;
import excepciones.NegocioException;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;

public class DialogBuscarPedido extends JDialog {
    private final Navegador navegador;

    private static final Color FONDO = new Color(0x73, 0x73, 0x73);
    private static final Color TEXTO = new Color(0x1E, 0x1E, 0x1E);
    private static final Color VERDE = new Color(0x8C, 0xB9, 0x8F);
    private static final Color VERDE_BORDE = new Color(0x4F, 0x8A, 0x55);

    private final JTextField txtNumPedido = new JTextField();
    private final JButton btnRegresar = crearBoton("regresar", TEXTO, Color.WHITE, TEXTO);
    private final JButton btnConfirmar = crearBoton("confirmar", VERDE, TEXTO, VERDE_BORDE);

    public DialogBuscarPedido(Frame parent, Navegador navegador) {
        super(parent, "Buscar pedido");
        this.navegador = navegador;
        initComponents();
    }

    private void initComponents() {
        setSize(640, 450);
        setLocationRelativeTo(getParent());
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 30, 40));
        setContentPane(panel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Título
        JLabel lblTitulo = new JLabel("Buscar pedido", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.PLAIN, 44));
        lblTitulo.setForeground(TEXTO);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.weightx = 1; gbc.weighty = 0.25;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(lblTitulo, gbc);

        // Etiqueta n. pedido
        JLabel lblNumPedido = new JLabel("n. pedido");
        lblNumPedido.setFont(new Font("SansSerif", Font.PLAIN, 40));
        lblNumPedido.setForeground(TEXTO);
        gbc.gridy = 1; gbc.gridwidth = 1; gbc.weightx = 0; gbc.weighty = 0.5;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(lblNumPedido, gbc);

        // Campo de texto
        txtNumPedido.setFont(new Font("SansSerif", Font.PLAIN, 24));
        txtNumPedido.setPreferredSize(new Dimension(250, 45));
        txtNumPedido.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
        gbc.gridx = 1; gbc.weightx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(txtNumPedido, gbc);

        // Botones
        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 60, 0));
        panelBotones.setOpaque(false);
        panelBotones.add(btnRegresar);
        panelBotones.add(btnConfirmar);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2; gbc.weighty = 0.25;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(panelBotones, gbc);

        btnRegresar.addActionListener(e -> dispose());

        btnConfirmar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(txtNumPedido.getText().isEmpty()){
                    JOptionPane.showMessageDialog(null, "Debe escribir el id del pedido", "Solo id del pedido", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                try{
                    PedidoDTO pedido = navegador.buscarPedido(Integer.parseInt(txtNumPedido.getText()));

                    if(pedido == null){
                        JOptionPane.showMessageDialog(null, "El pedido no fue encontrado", "peido no encontrado", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    else {
                        navegador.mostrarPanelMaterialesDevolver(Integer.parseInt(txtNumPedido.getText()));
                        txtNumPedido.setText("");
                        dispose();
                        return;
                    }
                }
                catch(NumberFormatException n){
                    JOptionPane.showMessageDialog(null, "Debe ingresar solo numeros" + n.getMessage(), "comprobar formato", JOptionPane.ERROR_MESSAGE);
                }
                catch(NegocioException ne){
                    JOptionPane.showMessageDialog(null, ne.getMessage(), "Pedido no valido para devolucion", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    private static JButton crearBoton(String texto, Color fondo, Color colorTexto, Color borde) {
        JButton boton = new JButton(texto);
        boton.setUI(new BasicButtonUI());
        boton.setBackground(fondo);
        boton.setForeground(colorTexto);
        boton.setFont(new Font("SansSerif", Font.PLAIN, 20));
        boton.setOpaque(true);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createLineBorder(borde));
        boton.setPreferredSize(new Dimension(200, 60));
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return boton;
    }

    // Accesores para usar desde tu controlador/coordinador
    public String getNumeroPedido() {
        return txtNumPedido.getText().trim();
    }

    public JButton getBtnConfirmar() {
        return btnConfirmar;
    }

    public JButton getBtnRegresar() {
        return btnRegresar;
    }
}