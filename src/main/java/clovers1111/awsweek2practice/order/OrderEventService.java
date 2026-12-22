package clovers1111.awsweek2practice.order;

import clovers1111.awsweek2practice.config.SqsOrderProperties;
import clovers1111.awsweek2practice.event.SqsProducerService;
import clovers1111.awsweek2practice.model.entity.AwsOrder;
import io.awspring.cloud.sqs.annotation.SqsListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionalEventListener;
import tools.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;

@Service
public class OrderEventService implements OrderEventPublisher, OrderEventListener {


    private final SqsOrderProperties sqsOrderProperties;
    private final SqsProducerService sqsProducerService;
    private final OrderConfirmationService orderConfirmationService;

    public OrderEventService(SqsOrderProperties sqsOrderProperties,
                             SqsProducerService sqsProducerService,
                             OrderConfirmationService orderConfirmationService) {
        this.sqsOrderProperties = sqsOrderProperties;
        this.sqsProducerService = sqsProducerService;
        this.orderConfirmationService = orderConfirmationService;
    }


    @TransactionalEventListener
    public void publishOrder(AwsOrder awsOrder) {
        sqsProducerService.sendMessage(sqsOrderProperties.endpoint(), awsOrder.getOrderId());
    }


    @Override
    @SqsListener("order-queue")
    public void finalizeOrder(String orderId) {
        orderConfirmationService.finalizeOrder(orderId);
    }
    
}
