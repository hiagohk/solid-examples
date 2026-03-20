package ISP.problema;

import ISP.Payment;

public class PaymentPixService implements PaymentService {

    @Override
    public void setlle(Payment payment) {
        // pagar pix
    }

    @Override
    public void sendEmail(Payment payment) {
        // nao implementado
    }

    @Override
    public void sendPushNotification(Payment payment) {
        // envia push apos realizar pagamento
    }
}