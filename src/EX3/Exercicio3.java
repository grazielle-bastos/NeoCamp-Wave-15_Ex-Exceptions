package EX3;

public class EX3 {

    public static void demonstraTryCatchFinallySemErro() {
        try {
            System.out.println("TRY: início");
            int resultado = 2 + 2;
            System.out.println("TRY: cálculo ok, resultado = " + resultado);
        } catch (Exception e) {
            System.out.println("CATCH: não deveria entrar aqui");
        } finally {
            System.out.println("FINALLY: sempre executa");
        }
    }
}
