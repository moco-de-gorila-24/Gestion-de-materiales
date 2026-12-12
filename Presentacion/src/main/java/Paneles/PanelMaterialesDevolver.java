package Paneles;

import Entidades.DetallePedido;
import control.Navegador;
import dtos.DetallePedidoDTO;
import dtos.PedidoDTO;
import excepciones.NegocioException;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class PanelMaterialesDevolver extends JPanel {
    private int idPedidoActual = 0;
    private final Navegador navegador;
    private PedidoDTO pedido;
    private List<DetallePedidoDTO> detalles;


    private static final Color FONDO = new Color(0x73, 0x73, 0x73);
    private static final Color TEXTO = new Color(0x1E, 0x1E, 0x1E);

    private static final String[] COLUMNAS = {
            "Modalidad", "Material", "Cantidad", "Unidad", "Precio", "Importe", "Aceptar"
    };
    private static final int COL_ACEPTAR = 6;

    private final DefaultTableModel modelo;
    private final JTable tabla;
    private final JButton btnRegresar = new JButton("regresar");

    public PanelMaterialesDevolver(Navegador navegador, int idPedido) {
        this.navegador = navegador;
        modelo = new DefaultTableModel(COLUMNAS, 0) {
            @Override
            public Class<?> getColumnClass(int columna) {
                return columna == COL_ACEPTAR ? Boolean.class : String.class;
            }

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return columna == COL_ACEPTAR;
            }
        };
        tabla = new JTable(modelo);
        cargarPedido(idPedido);

        initComponents();
    }

    public PanelMaterialesDevolver(Navegador navegador){
        this.navegador = navegador;
        modelo = new DefaultTableModel(COLUMNAS, 0) {
            @Override
            public Class<?> getColumnClass(int columna) {
                return columna == COL_ACEPTAR ? Boolean.class : String.class;
            }

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return columna == COL_ACEPTAR;
            }
        };
        tabla = new JTable(modelo);
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(0, 25));
        setBackground(FONDO);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 25, 30));
        setPreferredSize(new Dimension(820, 550));

        // Título
        JLabel lblTitulo = new JLabel("Materiales para devolver", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 40));
        lblTitulo.setForeground(TEXTO);
        add(lblTitulo, BorderLayout.NORTH);

        // Tabla
        configurarTabla();
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.setPreferredSize(new Dimension(0, 200));

        JPanel contenedorTabla = new JPanel(new BorderLayout());
        contenedorTabla.setOpaque(false);
        contenedorTabla.setBorder(BorderFactory.createEmptyBorder(40, 0, 0, 0));
        contenedorTabla.add(scroll, BorderLayout.NORTH);
        add(contenedorTabla, BorderLayout.CENTER);

        // Botón regresar
        btnRegresar.setUI(new BasicButtonUI());
        btnRegresar.setBackground(TEXTO);
        btnRegresar.setForeground(Color.WHITE);
        btnRegresar.setFont(new Font("SansSerif", Font.PLAIN, 16));
        btnRegresar.setOpaque(true);
        btnRegresar.setFocusPainted(false);
        btnRegresar.setBorder(BorderFactory.createLineBorder(TEXTO));
        btnRegresar.setPreferredSize(new Dimension(140, 40));
        btnRegresar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnRegresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cargarPedido(idPedidoActual);
                navegador.mostrarPanelMenuPrincipal();
            }
        });

        JPanel panelSur = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelSur.setOpaque(false);
        panelSur.add(btnRegresar);
        add(panelSur, BorderLayout.SOUTH);
    }

    private void configurarTabla() {
        tabla.setRowHeight(55);
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 16));
        tabla.setBackground(Color.WHITE);
        tabla.setForeground(TEXTO);
        tabla.setGridColor(new Color(0xEE, 0xEE, 0xEE));
        tabla.setShowVerticalLines(true);
        tabla.setShowHorizontalLines(true);
        tabla.setIntercellSpacing(new Dimension(1, 1));
        tabla.setSelectionBackground(new Color(0xE8, 0xF3, 0xE9));
        tabla.setSelectionForeground(TEXTO);
        tabla.setFillsViewportHeight(true);
        tabla.getTableHeader().setReorderingAllowed(false);

        JTableHeader header = tabla.getTableHeader();
        header.setPreferredSize(new Dimension(0, 55));
        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
        headerRenderer.setBackground(Color.WHITE);
        headerRenderer.setForeground(TEXTO);
        headerRenderer.setFont(new Font("SansSerif", Font.PLAIN, 16));
        headerRenderer.setHorizontalAlignment(SwingConstants.LEFT);
        headerRenderer.setVerticalAlignment(SwingConstants.TOP);
        headerRenderer.setBorder(BorderFactory.createEmptyBorder(5, 5, 0, 0));
        header.setDefaultRenderer(headerRenderer);

        DefaultTableCellRenderer celdaRenderer = new DefaultTableCellRenderer();
        celdaRenderer.setVerticalAlignment(SwingConstants.TOP);
        celdaRenderer.setBorder(BorderFactory.createEmptyBorder(5, 5, 0, 0));
        tabla.setDefaultRenderer(String.class, celdaRenderer);

        //agregarFila("Domicilio", "Cemento", "10", "sacos", "$50.00", "$500.00"); fila de prueba, me sacaba de onda por que cuando regresaba del panel siguiente se borraba sola por eso la comento
        modelo.addTableModelListener(new TableModelListener() {
            @Override
            public void tableChanged(TableModelEvent e) {
                if (e.getType() == TableModelEvent.UPDATE && e.getColumn() == COL_ACEPTAR) {
                    int fila = e.getFirstRow();
                    boolean marcado = (Boolean) modelo.getValueAt(fila, COL_ACEPTAR);

                    if (marcado) {
                        DetallePedidoDTO seleccionado = getDetalleSeleccionado(fila);
                        modelo.setValueAt(false, fila, COL_ACEPTAR);
                        navegador.mostrarPanelVerificarCondiciones(pedido, seleccionado.getMaterial());
                        System.out.println(seleccionado.getMaterial().getNombre());
                    }
                }
            }
        });
    }

    public void cargarPedido(int idPedido) {
        this.idPedidoActual = idPedido;

        limpiarTabla();
        try {
            this.pedido = navegador.buscarPedido(idPedido);
            detalles = navegador.cargarMaterialesPedido(pedido);
        } catch (NegocioException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Pedido no valido para devolucion", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (var detalle : pedido.getDetalles()) {
            agregarFila(pedido.getFormaSuministro(),
                    detalle.getMaterial().getNombre(),
                    String.valueOf(detalle.getCantidad()),
                    String.valueOf(detalle.getMaterial().getTipo()),
                    String.valueOf(detalle.getPrecioUnitario()),
                    String.valueOf(detalle.getImporte()));
        }
    }

    public void agregarFila(String modalidad, String material, String cantidad, String unidad, String precio, String importe) {
        modelo.addRow(new Object[]{modalidad, material, cantidad, unidad,
                precio, importe});
    }

    public void limpiarTabla() {
        modelo.setRowCount(0);
    }

    public DetallePedidoDTO getDetalleSeleccionado(int fila) {
        if (fila < 0 || fila >= pedido.getDetalles().size()) {
            return null;
        }
        return detalles.get(fila);
    }

    // Devuelve los índices de las filas con el checkbox "Aceptar" marcado.
    public List<Integer> getFilasAceptadas() {
        List<Integer> filas = new ArrayList<>();
        for (int i = 0; i < modelo.getRowCount(); i++) {
            if (Boolean.TRUE.equals(modelo.getValueAt(i, COL_ACEPTAR))) {
                filas.add(i);
            }
        }
        return filas;
    }

    public JTable getTabla() {
        return tabla;
    }

    public JButton getBtnRegresar() {
        return btnRegresar;
    }

    public int getIdPedidoActual() {
        return idPedidoActual;
    }

    public void setIdPedidoActual(int idPedidoActual) {
        this.idPedidoActual = idPedidoActual;
    }
}