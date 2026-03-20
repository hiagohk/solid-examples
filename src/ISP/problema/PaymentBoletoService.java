package ISP.problema;

import ISP.Payment;

public class PaymentBoletoService implements PaymentService {

    @Override
    public void setlle(Payment payment) {
        // pagar boleto
    }

    @Override
    public void sendEmail(Payment payment) {
        // envia email apos pagamento de boleto
    }

    @Override
    public void sendPushNotification(Payment payment) {
        // nao implementado
    }
}