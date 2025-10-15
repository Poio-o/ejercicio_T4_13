public class App {
    public static void main(String[] args) throws Exception {
        try {
            System.out.println("""
                    Este programa ordena tres números introducidos por teclado.
                    Por favor, vaya introduciendo los tres números y pulsando INTRO: """);

            int a = Integer.parseInt(System.console().readLine());
            int b = Integer.parseInt(System.console().readLine());
            int c = Integer.parseInt(System.console().readLine());
            if (a > b && b > c) {
                System.out.printf("Los números introducidos ordenados de menor a mayor son %d, %d y %d.", c, b, a);
            } else if (a > b && b < c && a > c) {
                System.out.printf("Los números introducidos ordenados de menor a mayor son %d, %d y %d.", b, c, a);
            } else if (a > b && b < c && c > a) {
                System.out.printf("Los números introducidos ordenados de menor a mayor son %d, %d y %d.", b, a, c);
            } else if (b > a && a > c) {
                System.out.printf("Los números introducidos ordenados de menor a mayor son %d, %d y %d.", c, a, b);
            } else if (b > a && a < c && b > c) {
                System.out.printf("Los números introducidos ordenados de menor a mayor son %d, %d y %d.", a, c, b);
            } else if (b > a && b < c) {
                System.out.printf("Los números introducidos ordenados de menor a mayor son %d, %d y %d.", a, b, c);
            }
        } catch (NumberFormatException e) {
            System.out.println("Por favor, introduzva un número válido");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado");
        }
    }
}
