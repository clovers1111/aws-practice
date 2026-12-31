package clovers1111.awsweek2practice.config;

import org.springframework.util.StringUtils;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;

final class AwsCredentialsProviders {

    private AwsCredentialsProviders() {}

    /**
     * Static keys are only configured for local use (the per-service IAM users). With no keys configured,
     * the SDK default chain is used, which resolves the task role when running in ECS.
     */
    static AwsCredentialsProvider from(String accessKey, String secretKey) {
        final boolean hasAccessKey = StringUtils.hasText(accessKey);
        if (hasAccessKey != StringUtils.hasText(secretKey)) {
            throw new IllegalStateException("AWS access key and secret key must be set together, or not at all");
        }
        return hasAccessKey
                ? StaticCredentialsProvider.create(AwsBasicCredentials.create(accessKey, secretKey))
                : DefaultCredentialsProvider.builder().build();
    }
}
