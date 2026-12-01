import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JSlider;

public class VistaDeslizadores extends JFrame {
    private static final int SEPARACION = 5;
    private static final int MAXIMO_HORIZONTAL = 50;
    private static final int MAXIMO_VERTICAL = 10;
    private static final int MARCA_MAYOR = 10;
    private static final int MARCA_MENOR = 1;

    private JSlider deslizadorHorizontal;
    private JSlider deslizadorVertical;
    private PanelMensaje panelMensaje;
    private JMenuBar barraMenu;
    private JMenu menuArchivo;
    private JMenuItem itemSalir;

    public void iniciarComponentes() {
        setTitle("Demostracion de Deslizadores - JSlider");
        setLayout(new BorderLayout(SEPARACION, SEPARACION));
        getContentPane().setBackground(Color.WHITE);

        deslizadorHorizontal = new JSlider(JSlider.HORIZONTAL);
        deslizadorVertical = new JSlider(JSlider.VERTICAL);
        panelMensaje = new PanelMensaje("Welcome to Java");
    }

    public void configurarEntradas() {
        deslizadorHorizontal.setMaximum(MAXIMO_HORIZONTAL);
        deslizadorHorizontal.setValue(0);
        deslizadorHorizontal.setPaintLabels(true);
        deslizadorHorizontal.setPaintTicks(true);
        deslizadorHorizontal.setMajorTickSpacing(MARCA_MAYOR);
        deslizadorHorizontal.setMinorTickSpacing(MARCA_MENOR);
        deslizadorHorizontal.setPaintTrack(false);
        deslizadorHorizontal.setBackground(Color.WHITE);

        deslizadorVertical.setInverted(true);
        deslizadorVertical.setMaximum(MAXIMO_VERTICAL);
        deslizadorVertical.setValue(0);
        deslizadorVertical.setPaintLabels(true);
        deslizadorVertical.setPaintTicks(true);
        deslizadorVertical.setMajorTickSpacing(MARCA_MAYOR);
        deslizadorVertical.setMinorTickSpacing(MARCA_MENOR);
        deslizadorVertical.setBackground(Color.WHITE);
    }

    // POSTULADO 6: Registro explicito entre Event Source y Event Listener
    public void registrarOyentes(ManejadorDeslizadores oyente) {
        deslizadorHorizontal.addChangeListener(oyente);
        deslizadorVertical.addChangeListener(oyente);
    }

    public void ensamblarSalidas() {
        add(panelMensaje, BorderLayout.CENTER);
        add(deslizadorVertical, BorderLayout.EAST);
        add(deslizadorHorizontal, BorderLayout.SOUTH);
    }

    public void configurarNavegabilidad(ManejadorDeslizadores oyente) {
        barraMenu = new JMenuBar();
        menuArchivo = new JMenu("Archivo");
        itemSalir = new JMenuItem("Salir");

        itemSalir.addActionListener(oyente);
        menuArchivo.add(itemSalir);
        barraMenu.add(menuArchivo);
        setJMenuBar(barraMenu);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public JSlider getDeslizadorHorizontal() {
        return deslizadorHorizontal;
    }

    public JSlider getDeslizadorVertical() {
        return deslizadorVertical;
    }

    public PanelMensaje getPanelMensaje() {
        return panelMensaje;
    }

    public JMenuItem getItemSalir() {
        return itemSalir;
    }
}