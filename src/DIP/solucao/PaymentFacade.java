package DIP.solucao;
import DIP.Payment;

public class PaymentFacade {

    private final PaymentService service;

    public PaymentFacade(PaymentService service) {
        this.service = service;
    }

    public void process(Payment payment){
       service.setlle(payment);
    }
}