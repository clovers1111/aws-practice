package clovers1111.awsweek2practice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import software.amazon.awssdk.services.sns.SnsClient;

@Configuration
public class SnsConfig {

    @Bean
    @Primary
    public SnsClient snsClient(SnsProperties properties) {
        return SnsClient.builder()
                .credentialsProvider(AwsCredentialsProviders.from(properties.accessKey(), properties.secretKey()))
                .region(properties.region())
                .build();
    }
}
