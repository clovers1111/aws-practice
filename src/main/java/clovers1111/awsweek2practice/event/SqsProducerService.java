package clovers1111.awsweek2practice.event;

import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.SendMessageRequest;
import software.amazon.awssdk.services.sqs.model.SendMessageResponse;

@Service
public class SqsProducerService {
    private final SqsClient sqsClient;


    public SqsProducerService(SqsClient sqsClient) {
        this.sqsClient = sqsClient;
    }

    public String sendMessage(String queueUrl, String messageBody) {
        SendMessageRequest sendMsgRequest = SendMessageRequest.builder()
                .queueUrl(queueUrl)
                .messageBody(messageBody)
                .build();

        SendMessageResponse response = sqsClient.sendMessage(sendMsgRequest);
        return response.messageId();
    }
}
