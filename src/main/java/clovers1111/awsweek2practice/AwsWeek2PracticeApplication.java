package clovers1111.awsweek2practice;

import clovers1111.awsweek2practice.config.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties({S3ClientProperties.class, S3BucketProperties.class, LocalProperties.class, SqsClientProperties.class, SqsOrderProperties.class, SnsProperties.class, SnsOrderProperties.class})
public class AwsWeek2PracticeApplication {

    public static void main(String[] args) {
        SpringApplication.run(AwsWeek2PracticeApplication.class, args);
    }

}
