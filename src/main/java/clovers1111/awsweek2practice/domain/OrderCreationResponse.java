package clovers1111.awsweek2practice.domain;

public record OrderCreationResponse(String uuid, S3UploadStatus s3UploadStatus) {

    public static OrderCreationResponse from(String uuid) {
        return new OrderCreationResponse(uuid, S3UploadStatus.UPLOADED);
    }
}
