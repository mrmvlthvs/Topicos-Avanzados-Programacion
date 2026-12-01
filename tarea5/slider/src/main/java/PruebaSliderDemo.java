import javax.swing.JOptionPane;

public class PruebaSliderDemo {
    private VistaDeslizadores vista;
    private ManejadorDeslizadores oyente;

    public void meta(){
        String titulo = "Demostracion de Deslizadores";
        String mensaje = "Programa grafico que permite desplazar un mensaje en "
                + "pantalla utilizando dos deslizadores.";

        JOptionPane.showMessageDialog(null, mensaje, titulo,
                JOptionPane.INFORMATION_MESSAGE);
    }

    /*
     * Los 7 Postulados del Manejo de Eventos (Observer):
     * 1. Event: Objetos ChangeEvent y ActionEvent creados por la JVM.
     * 2. Event Source: deslizadorHorizontal, deslizadorVertical, itemSalir.
     * 3. Event Listener: Objeto oyente de la clase ManejadorDeslizadores.
     * 4. Event Handler: Metodos stateChanged() y actionPerformed().
     * 5. Hilo EDT: Los handlers corren en el Event Dispatch Thread.
     * 6. Registro: addChangeListener(oyente) y addActionListener(oyente).
     * 7. Interfaz: Implementacion de ChangeListener y ActionListener.
     */

    // -------------------- I. INICIO DE COMPONENTES GRAFICOS ------------------

    public void inicio() {
        vista = new VistaDeslizadores();
        vista.iniciarComponentes();
        vista.configurarEntradas();
    }

    // -------------------- II. DATOS ------------------------------------------
    // NO HAY ENTRADA DE DATOS CRUDOS.

    // -------------------- III. TRANSFORMACIONES POR EVENTOS ------------------
    public void proceso() {
        oyente = new ManejadorDeslizadores(vista);
        vista.registrarOyentes(oyente);
    }

    // -------------------- IV. RESULTADOS O SALIDAS ---------------------------
    public void resultados() {
        vista.ensamblarSalidas();
    }

    // -------------------- V. NAVEGABILIDAD -----------------------------------
    public void navegabilidad() {
        vista.configurarNavegabilidad(oyente);
    }

    public static void main(String[] args) {
        PruebaSliderDemo prueba = new PruebaSliderDemo();

        prueba.meta();
        prueba.inicio();
        prueba.proceso();
        prueba.resultados();
        prueba.navegabilidad();
    }
}