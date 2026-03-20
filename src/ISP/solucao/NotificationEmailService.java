package ISP.solucao;

import ISP.Payment;

interface NotificationEmailService {
    public void send(Payment payment);
}
