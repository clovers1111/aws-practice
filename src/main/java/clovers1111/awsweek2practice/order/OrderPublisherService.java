package clovers1111.awsweek2practice.order;

import clovers1111.awsweek2practice.config.SqsOrderProperties;
import clovers1111.awsweek2practice.event.SqsProducerService;
import org.springframework.stereotype.Service;

@Service
public class OrderPublisherService {
    private final SqsOrderProperties sqsOrderProperties;
    private final SqsProducerService sqsProducerService;

    public OrderPublisherService(SqsOrderProperties sqsOrderProperties, SqsProducerService sqsProducerService) {
        this.sqsOrderProperties = sqsOrderProperties;
        this.sqsProducerService = sqsProducerService;
    }
    
    public String publishOrderCreation(String orderId) {
        return sqsProducerService.sendMessage(sqsOrderProperties.endpoint(), orderId);
    }
}
