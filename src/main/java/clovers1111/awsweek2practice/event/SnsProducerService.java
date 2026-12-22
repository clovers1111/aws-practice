package clovers1111.awsweek2practice.event;

import io.awspring.cloud.sns.core.SnsTemplate;
import org.springframework.stereotype.Service;

@Service
public class SnsProducerService {

    private final SnsTemplate snsTemplate;

    public SnsProducerService(SnsTemplate snsTemplate) {
        this.snsTemplate = snsTemplate;
    }

    public void publish(String topicArn, Object payload) {
        snsTemplate.convertAndSend(topicArn, payload);
    }
}