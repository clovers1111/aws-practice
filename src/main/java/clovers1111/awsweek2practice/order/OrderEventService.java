package clovers1111.awsweek2practice.order;

import clovers1111.awsweek2practice.config.SqsOrderProperties;
import clovers1111.awsweek2practice.event.SqsProducerService;
import clovers1111.awsweek2practice.model.entity.AwsOrder;
import io.awspring.cloud.sqs.annotation.SqsListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;

@Service
public class OrderEventService implements OrderEventPublisher, OrderEventListener {


    private final SqsOrderProperties sqsOrderProperties;
    private final SqsProducerService sqsProducerService;

    public OrderEventService(SqsOrderProperties sqsOrderProperties, SqsProducerService sqsProducerService) {
        this.sqsOrderProperties = sqsOrderProperties;
        this.sqsProducerService = sqsProducerService;
    }


    
    public void publishOrder(AwsOrder awsOrder) {
        sqsProducerService.sendMessage(sqsOrderProperties.endpoint(), awsOrder.getOrderId());
    }


    @Override
    @SqsListener("o")
    public void listenForOrder(String orderId) {

    }
}
