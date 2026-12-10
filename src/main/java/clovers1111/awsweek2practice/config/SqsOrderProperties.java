package clovers1111.awsweek2practice.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "sqs.order")
public record SqsOrderProperties(String endpoint) {}
