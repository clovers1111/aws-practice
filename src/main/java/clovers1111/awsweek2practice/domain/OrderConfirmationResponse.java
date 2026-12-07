package clovers1111.awsweek2practice.domain;

import software.amazon.awssdk.services.s3.model.HeadObjectResponse;

import java.util.function.Consumer;

public record OrderConfirmationResponse(S3UploadStatus s3UploadStatus) {

    public static OrderConfirmationResponse NOT_FOUND() {
        return new OrderConfirmationResponse(S3UploadStatus.NOT_FOUND);
    }

    public static OrderConfirmationResponse PENDING() {
        return new OrderConfirmationResponse(S3UploadStatus.PENDING);
    }

    public static OrderConfirmationResponse UPLOADED() {
        return new OrderConfirmationResponse(S3UploadStatus.UPLOADED);
    }

}
