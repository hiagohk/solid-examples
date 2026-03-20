package DIP.problema;

import DIP.Payment;
import DIP.PaymentType;

public class PaymentFacade {

    public void settle(Payment payment){

        if (PaymentType.PIX.equals(payment.type())){
            // pagar pix
        }else if (PaymentType.BOLETO.equals(payment.type())){
            // pagar boleto
        } else if(PaymentType.TED.equals(payment.type())){
            // pagar ted
        }
    }
}