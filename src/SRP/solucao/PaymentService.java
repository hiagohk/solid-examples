package SRP.solucao;

import SRP.Payment;
import SRP.solucao.PaymentValidator;

public class PaymentService {
    private final PaymentValidator validator;
    private final PaymentRepository repository;
    private final PaymentNotification notification;
    public PaymentService(PaymentValidator validator,
                          PaymentRepository repository,
                          PaymentNotification notification) {
        this.validator = validator;
        this.repository = repository;
        this.notification = notification;
    }

    public void settle(Payment payment){

        // valida
        validator.validate(payment);

        // salva
        repository.save(payment);

        // notifica
        notification.send(payment);

    }
}