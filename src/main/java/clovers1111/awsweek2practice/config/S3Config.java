package clovers1111.awsweek2practice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;

@Configuration
public class S3Config {

    @Bean
    public S3Client s3Client(S3ClientProperties properties) {
        return S3Client.builder()
                .region(properties.region())
                .credentialsProvider(AwsCredentialsProviders.from(properties.accessKey(), properties.secretKey()))
                .build();

    }

    @Bean
    public S3Presigner s3Presigner(S3ClientProperties properties) {
        return S3Presigner.builder()
                .credentialsProvider(AwsCredentialsProviders.from(properties.accessKey(), properties.secretKey()))
                .region(properties.region())
                .build();
    }

}
