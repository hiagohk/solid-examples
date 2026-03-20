package ISP.solucao;

import ISP.Payment;

public class PaymentBoletoService implements PaymentService, NotificationEmailService {

    @Override
    public void setlle(Payment payment) {
        // pagar boleto
    }

    @Override
    public void send(Payment payment) {
        // envia email apos pagamento de boleto
    }
}