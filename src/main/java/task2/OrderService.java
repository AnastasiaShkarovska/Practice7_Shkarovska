package task2;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.university.Order;

public class OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    public void checkout(Order order) {
        try {
            processPayment(order);
            log.info("Order {} for user {} processed successfully", order.id(), order.userEmail());
        } catch (PaymentGatewayException e) {
            // логування та обгортання в unchecked
            log.error("Payment failed for order {} and user {}", order.id(), order.userEmail(), e);
            throw new OrderProcessingException(
                    "Cannot process order " + order.id() + " for user " + order.userEmail(), e
            );
        }
    }

    private void processPayment(Order order) throws PaymentGatewayException {
        throw new PaymentGatewayException("Payment gateway timeout");
    }
}