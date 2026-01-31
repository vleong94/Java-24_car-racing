import controller.CampeonatoController;

public class Main {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("           CARRERA COCHES JAVA           ");
        System.out.println("=========================================");
        System.out.println();

        try {
            CampeonatoController app = new CampeonatoController();
            app.configurar();
            app.iniciar();
        } catch (Exception e) {
            System.out.println("!!! ERROR CRÍTICO!!!");
            System.out.println("Detalle: " + e.getMessage());
        }
    }
}