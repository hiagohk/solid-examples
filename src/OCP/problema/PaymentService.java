package OCP.problema;

import OCP.Payment;

import java.math.BigDecimal;

public class PaymentService {

    public void settle(Payment payment){

        if (payment.type().equals("PIX")){
            // pagar pix
        }else if (payment.type().equals("BOLETO")){
            // pagar boleto
        } else if(payment.type().equals("TED")){
            // pagar ted
        }
    }
}