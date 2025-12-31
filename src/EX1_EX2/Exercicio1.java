package EX1_EX2;

import exceptions.DivisaoPorZeroException;

public class Ex1 {

    public int CalculaDivisao(int numerador, int denominador) throws DivisaoPorZeroException {
        if (denominador == 0) {
            throw new DivisaoPorZeroException();
        }
        return numerador / denominador;
    }

    public void executaDivisao() throws DivisaoPorZeroException {
        CalculaDivisao(10,0);
    }
}
