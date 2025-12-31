package EX1_EX2;

import exceptions.DivisaoPorZeroException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Ex1 calculadora = new Ex1();

        try {
            int resultado = calculadora.CalculaDivisao(10, 0);
            System.out.println("Resultado: " + resultado);
        } catch (DivisaoPorZeroException e) {
            System.out.println(e.getMessage());
        }

        Ex2 validaEntrada = new Ex2();
        validaEntrada.processaEntrada(-5);
    }

    //Ex.3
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