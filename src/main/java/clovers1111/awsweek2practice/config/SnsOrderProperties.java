package clovers1111.awsweek2practice.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "sns.order")
public record SnsOrderProperties(String topic) {
}
