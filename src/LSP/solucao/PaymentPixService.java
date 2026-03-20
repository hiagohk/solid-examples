package LSP.solucao;

import LSP.Payment;

public class PaymentPixService {

    // Solucao: Extender somente classes que adicionem comportamentos que facam sentido
    // Somente no caso em que Subclasses podem ser substituidas por suas classes pai
    // Nesse caso em especifico nao faz sentido extender PaymentService porque o Pagamento de pix
    // nao e bancarizado
    public void setlle(Payment payment) {
        // pagar boleto
    }
}