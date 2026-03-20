package LSP.problema;

import LSP.Payment;

public class PaymentPixService extends PaymentService {

    @Override
    public void setlle(Payment payment) {
        // pagar boleto
    }

    @Override
    public void bancarization(Payment payment) {
        // Pix nao e bancarizado estamos adicionando um comportamento indevido.
    }
}