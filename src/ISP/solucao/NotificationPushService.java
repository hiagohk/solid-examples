package ISP.solucao;

import ISP.Payment;

interface NotificationPushService {
    public void send(Payment payment);
}
