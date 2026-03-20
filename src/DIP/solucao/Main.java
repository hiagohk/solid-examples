package DIP.solucao;

import DIP.Payment;
import DIP.PaymentType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        Payment payment = new Payment(UUID.randomUUID(),
                PaymentType.PIX,
                BigDecimal.valueOf(10),
                LocalDateTime.now());
        PaymentService service = new PaymentPixService();
        PaymentFacade facade = new PaymentFacade(service);
        facade.process(payment);
    }
}
