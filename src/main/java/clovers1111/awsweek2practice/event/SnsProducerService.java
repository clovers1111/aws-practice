package clovers1111.awsweek2practice.event;

import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.PublishRequest;

@Service
public class SnsProducerService {

    private final SnsClient snsClient;

    public SnsProducerService(SnsClient snsClient) {
        this.snsClient = snsClient;
    }

    public void publish(String topic, String payload) {
        final PublishRequest request = PublishRequest
                .builder().message(payload).topicArn(topic).build();
        snsClient.publish(request);
    }
}