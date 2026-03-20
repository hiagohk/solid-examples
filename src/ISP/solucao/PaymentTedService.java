package ISP.solucao;

import ISP.Payment;

public class PaymentTedService implements PaymentService, NotificationEmailService {

    @Override
    public void setlle(Payment payment) {
        // pagar ted
    }

    @Override
    public void send(Payment payment) {
        // envia email apos realizar ted
    }
}