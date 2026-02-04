package br.com.dio.OrderManagementAPI.domain.patterns.observer;

import br.com.dio.OrderManagementAPI.domain.event.OrderPaidEvent;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class NotificationListener {
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void sendEmail(OrderPaidEvent event) {
        // Simulação de envio de email
        System.out.println("EMAIL: Enviando comprovante para o pedido " + event.order().getId());
        System.out.println("Status atual: " + event.order().getState().getDbValue());
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void sendSms(OrderPaidEvent event) {
        // Simulação de envio de SMS
        System.out.println("SMS: Pagamento confirmado para o pedido " + event.order().getId());
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void notifyStock(OrderPaidEvent event) {
        // Simulação de baixa no estoque
        System.out.println("ESTOQUE: Separando itens do pedido " + event.order().getId());
    }
}
