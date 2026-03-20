package ISP.solucao;

import ISP.Payment;

public class PaymentPixService implements PaymentService, NotificationPushService {

    @Override
    public void setlle(Payment payment) {
        // pagar pix
    }

    @Override
    public void send(Payment payment) {
        // envia push apos realizar pix
    }
}