package clovers1111.awsweek2practice.order;

import clovers1111.awsweek2practice.config.S3BucketProperties;
import clovers1111.awsweek2practice.domain.*;
import clovers1111.awsweek2practice.model.entity.AwsOrder;
import clovers1111.awsweek2practice.repository.OrderRepository;
import clovers1111.awsweek2practice.storage.S3StorageService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final S3StorageService s3StorageService;
    private final S3BucketProperties s3BucketProperties;
    private final ApplicationEventPublisher applicationEventPublisher;

    public OrderService(OrderRepository orderRepository, S3StorageService s3StorageService, S3BucketProperties s3BucketProperties, OrderEventService orderPublisherService, ApplicationEventPublisher applicationEventPublisher) {
        this.orderRepository = orderRepository;
        this.s3StorageService = s3StorageService;
        this.s3BucketProperties = s3BucketProperties;
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @Transactional
    public OrderCreationResponse createOrderWithMultipart(MultipartFile mp, OrderCreationRequest orderRequest) throws IOException {
        final AwsOrder order = awsOrderFrom(orderRequest);

        final String orderId = orderRepository.saveAndFlush(order).getOrderId();

        // This really should be abstracted, but this isn't being maintained.
        s3StorageService.upload(mp, mp.getBytes().length, orderId);

        order.setUploadStatus(S3UploadStatus.PENDING);

        // I would appreciate it if these were side effects rather than hardcoded, but I don;t carr
        applicationEventPublisher.publishEvent(order);

        return OrderCreationResponse.from(orderId);
    }

    @Transactional
    public S3OrderPresignedCreationResponse createOrderWithPresigned(OrderCreationRequest orderCreationRequest) {
        final AwsOrder order = awsOrderFrom(orderCreationRequest);

        final String orderId = orderRepository.saveAndFlush(order).getOrderId();

        final String s3UploadUrl = this.s3StorageService.generatePresignRequest(orderId, null).url();

        applicationEventPublisher.publishEvent(order);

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
