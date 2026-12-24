package clovers1111.awsweek2practice.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;
import software.amazon.awssdk.regions.Region;


@ConfigurationProperties(prefix = "aws.sqs.client")
@Validated
public record SqsClientProperties(Region region, String accessKey, String secretKey) {}
