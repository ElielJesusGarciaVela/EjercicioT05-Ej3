public class App {
    public static void main(String[] args) throws Exception {
        try {
            // Bucle Do-While
            int i = 1;
            int num = 0;
            System.out.println("Bucle Do-While");
            do {
                System.out.print(num + " ");
                num += 5;
                i += 1;
            } while (i < 22);
        } catch (NumberFormatException ex) {
            System.out.println("Introduce un número");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado");
        }
    }
}
