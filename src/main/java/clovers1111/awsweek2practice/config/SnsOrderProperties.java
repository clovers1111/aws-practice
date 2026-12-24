package clovers1111.awsweek2practice.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "aws.sns.topic")
public record SnsOrderProperties(String orderCreated) {
}
