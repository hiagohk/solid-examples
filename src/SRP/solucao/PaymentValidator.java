package SRP.solucao;

import SRP.Payment;

import java.math.BigDecimal;

public class PaymentValidator {
    public void validate(Payment payment){
        if (payment.value().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor do pagamento precisa ser maior que zero!");
        }
    }
}
