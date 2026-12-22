package clovers1111.awsweek2practice.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;
import software.amazon.awssdk.regions.Region;

@ConfigurationProperties(prefix = "aws.sns.client")
@Validated
public record SnsProperties(Region region, String accessKey, String secretKey) {}
