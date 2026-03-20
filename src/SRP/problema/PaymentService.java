package SRP.problema;

import SRP.Payment;

import java.math.BigDecimal;

public class PaymentService {

    public void settle(Payment payment){

        // validate
        if (payment.value().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor do pagamento precisa ser maior que zero!");
        }
        // save
        this.save(payment);

        // send notification
        System.out.println("Envia notificação de pagamento realizado!");

    }

    private void save(Payment payment){
        // save payment
    }
}