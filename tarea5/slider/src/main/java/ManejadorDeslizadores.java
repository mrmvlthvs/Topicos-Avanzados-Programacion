import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

// POSTULADO 3: Event Listener delegado fuera de la clase visual
// POSTULADO 7: Implementa las interfaces ChangeListener y ActionListener
public class ManejadorDeslizadores implements ChangeListener, ActionListener {
    private VistaDeslizadores vista;

    public ManejadorDeslizadores(VistaDeslizadores vista) {
        this.vista = vista;
    }

    // POSTULADO 4: Event Handler concreto para cambios en deslizadores
    // POSTULADO 5: Ejecutado en el EDT sin bloquear la interfaz grafica
    @Override
    public void stateChanged(ChangeEvent evento) {
        Object fuente;
        double valor;
        double maximo;
        double nuevaCoordenada;

        // POSTULADO 1: evento es el objeto generado por la JVM
        // POSTULADO 2: fuente identifica al componente Event Source
        fuente = evento.getSource();

        if (fuente == vista.getDeslizadorHorizontal()) {
            valor = vista.getDeslizadorHorizontal().getValue();
            maximo = vista.getDeslizadorHorizontal().getMaximum();
            nuevaCoordenada = (valor * vista.getPanelMensaje().getWidth())
                    / maximo;
            vista.getPanelMensaje().setCoordenadaX((int) nuevaCoordenada);
        }

        if (fuente == vista.getDeslizadorVertical()) {
            valor = vista.getDeslizadorVertical().getValue();
            maximo = vista.getDeslizadorVertical().getMaximum();
            nuevaCoordenada = (valor * vista.getPanelMensaje().getHeight())
                    / maximo;
            vista.getPanelMensaje().setCoordenadaY((int) nuevaCoordenada);
        }
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == vista.getItemSalir()) System.exit(0);
    }
}