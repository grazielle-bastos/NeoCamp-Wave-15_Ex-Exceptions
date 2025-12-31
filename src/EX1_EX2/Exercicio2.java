package EX1_EX2;

import exceptions.OperacaoInvalidaRuntimeException;

public class Ex2 {
    public void validaNumeroPositivo(int valor) {
        if (valor < 0) {
        throw new OperacaoInvalidaRuntimeException("Valor negativo não permitido: " + valor);
        }
        System.out.println("Valor válido: " + valor);
    }

    public void processaEntrada(int valor) {
        validaNumeroPositivo(valor);
        System.out.println("Processamento concluído");
    }


}
