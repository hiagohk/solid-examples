package ISP.problema;

import ISP.Payment;

interface PaymentService {
    public void setlle(Payment payment);
    public void sendEmail(Payment payment);
    public void sendPushNotification(Payment payment);
}
