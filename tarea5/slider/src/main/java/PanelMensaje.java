import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.JPanel;

public class PanelMensaje extends JPanel {
    private static final int ANCHO_PREFERIDO = 360;
    private static final int ALTO_PREFERIDO = 200;
    private static final int X_INICIAL = 20;
    private static final int Y_INICIAL = 40;
    private static final int TAMANO_FUENTE = 16;

    private String mensaje;
    private int coordenadaX;
    private int coordenadaY;

    public PanelMensaje(String mensaje) {
        this.mensaje = mensaje;
        this.coordenadaX = X_INICIAL;
        this.coordenadaY = Y_INICIAL;
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(ANCHO_PREFERIDO, ALTO_PREFERIDO));
    }

    public void setCoordenadaX(int coordenadaX) {
        this.coordenadaX = coordenadaX;
        repaint();
    }

    public void setCoordenadaY(int coordenadaY) {
        this.coordenadaY = coordenadaY;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        g.setFont(new Font("SansSerif", Font.BOLD, TAMANO_FUENTE));
        g.drawString(mensaje, coordenadaX, coordenadaY);
    }
}