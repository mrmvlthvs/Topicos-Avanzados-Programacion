import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

// POSTULADO 7: La clase oyente implementa la interfaz de escucha EventHandler<ActionEvent>
public class ManejadorMenu implements EventHandler<ActionEvent> {
    private VistaMenu vista;

    public ManejadorMenu(VistaMenu vista) {
        this.vista = vista;
    }

    // POSTULADO 4: Firma del método abstracto definido por la interfaz EventHandler (LINEA 16)
    // POSTULADO 7: Este método es invocado automáticamente por la fuente cuando ocurre el ActionEvent
    @Override
    public void handle(ActionEvent evento) { // POSTULADO 1: 'evento' encapsula los datos de la acción ocurrida
        // POSTULADO 5: Implementación concreta de la respuesta al evento dentro del oyente
        // POSTULADO 1 y 2: Se consulta al objeto evento cuál fue el componente fuente que lo originó
        Object fuente = evento.getSource();

        if (fuente == vista.getItemNuevo()) 
            vista.actualizarMensaje("Has presionado la opcion Nuevo");
        else if (fuente == vista.getItemAbrir()) 
            vista.actualizarMensaje("Has presionado la opcion Abrir");
        else if (fuente == vista.getItemCopiar()) 
            vista.actualizarMensaje("Has presionado la opcion Copiar");
        else if (fuente == vista.getItemPegar()) 
            vista.actualizarMensaje("Has presionado la opcion Pegar");
        else if (fuente == vista.getItemSalir()) Platform.exit();
        
    }
}