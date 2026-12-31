package clovers1111.awsweek2practice.order;

import clovers1111.awsweek2practice.config.SnsOrderProperties;
import clovers1111.awsweek2practice.config.SqsOrderProperties;
import clovers1111.awsweek2practice.event.SnsProducerService;
import clovers1111.awsweek2practice.event.SqsProducerService;
import clovers1111.awsweek2practice.model.entity.AwsOrder;
import io.awspring.cloud.sqs.annotation.SqsListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionalEventListener;
import tools.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;

@Service
public class OrderEventService implements OrderEventPublisher, OrderEventListener {


    private final OrderConfirmationService orderConfirmationService;
    private final SnsProducerService snsProducerService;
    private final SnsOrderProperties snsOrderProperties;

    public OrderEventService(OrderConfirmationService orderConfirmationService,
                             SnsProducerService snsProducerService,
                             SnsOrderProperties snsOrderProperties) {
        this.orderConfirmationService = orderConfirmationService;
        this.snsProducerService = snsProducerService;
        this.snsOrderProperties = snsOrderProperties;
    }


    @TransactionalEventListener
    public void publishOrder(AwsOrder awsOrder) {
        snsProducerService.publish(snsOrderProperties.orderCreated(), awsOrder.getOrderId());
    }


    @Override
    @SqsListener(value = "${aws.sqs.queue.order-created}")
    public void finalizeOrder(String orderId) {
        orderConfirmationService.finalizeOrder(orderId);
    }

    @SqsListener(value = "${aws.sqs.queue.order-notifications}")
    public void handleNotification(String orderId) {
        // do notification stuff
    }


    
}
