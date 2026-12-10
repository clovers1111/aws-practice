package clovers1111.awsweek2practice.order;

import clovers1111.awsweek2practice.config.S3BucketProperties;
import clovers1111.awsweek2practice.domain.*;
import clovers1111.awsweek2practice.model.entity.AwsOrder;
import clovers1111.awsweek2practice.repository.OrderRepository;
import clovers1111.awsweek2practice.storage.S3StorageService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.services.s3.model.PutObjectResponse;

import java.io.IOException;
import java.util.UUID;

@Service
public class OrderCreationService {

    private final OrderRepository orderRepository;
    private final S3StorageService s3StorageService;
    private final S3BucketProperties s3BucketProperties;
    private final OrderPublisherService orderPublisherService;

    public OrderCreationService(OrderRepository orderRepository, S3StorageService s3StorageService, S3BucketProperties s3BucketProperties, OrderPublisherService orderPublisherService) {
        this.orderRepository = orderRepository;
        this.s3StorageService = s3StorageService;
        this.s3BucketProperties = s3BucketProperties;
        this.orderPublisherService = orderPublisherService;
    }

    @Transactional
    public OrderCreationResponse createOrderWithMultipart(MultipartFile mp, OrderCreationRequest orderRequest) throws IOException {
        final AwsOrder order = awsOrderFrom(orderRequest);

        final String orderId = orderRepository.saveAndFlush(order).getOrderId();

        s3StorageService.upload(mp, mp.getBytes().length, orderId);

        order.setUploadStatus(S3UploadStatus.PENDING);

        orderPublisherService.publishOrderCreation(orderId);

        return OrderCreationResponse.from(orderId);
    }

    @Transactional
    public S3OrderPresignedCreationResponse createOrderWithPresigned(OrderCreationRequest orderCreationRequest) {
        final AwsOrder order = awsOrderFrom(orderCreationRequest);

        final String orderId = orderRepository.saveAndFlush(order).getOrderId();

        final String s3UploadUrl = this.s3StorageService.generatePresignRequest(orderId, null).url();

        orderPublisherService.publishOrderCreation(orderId);

        return S3OrderPresignedCreationResponse.from(s3UploadUrl, orderId);
    }

    private AwsOrder awsOrderFrom(OrderCreationRequest orderCreationRequest) {
        return AwsOrder.builder()
                .description(orderCreationRequest.description())
                .bucket(s3BucketProperties.url())
                .uploadStatus(S3UploadStatus.PENDING)
                .build();
    }

}
