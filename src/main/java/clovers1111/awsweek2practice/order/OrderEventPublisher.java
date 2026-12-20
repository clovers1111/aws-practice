package clovers1111.awsweek2practice.order;

import clovers1111.awsweek2practice.model.entity.AwsOrder;

public interface OrderEventPublisher {
    void publishOrder(AwsOrder order);
}
