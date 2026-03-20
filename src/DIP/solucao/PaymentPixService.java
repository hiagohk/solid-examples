package DIP.solucao;

import DIP.Payment;

public class PaymentPixService implements PaymentService {

    @Override
    public void setlle(Payment payment) {
        // pagar pix
        System.out.println("Pagamento de PIX realizado com sucesso!");
    }
}