package clovers1111.awsweek2practice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.SqsClient;

@Configuration
public class SqsConfig {

    @Bean
    public SqsClient sqsClient(SqsClientProperties properties) {
        return SqsClient.builder()
                .region(properties.region())
                .credentialsProvider(AwsCredentialsProviders.from(properties.accessKey(), properties.secretKey()))
                .build();
    }

    @Bean
    public SqsAsyncClient sqsAsyncClient(SqsClientProperties properties) {
        return SqsAsyncClient
                .builder()
                .region(properties.region())
                .credentialsProvider(AwsCredentialsProviders.from(properties.accessKey(), properties.secretKey()))
                .build();
    }
}