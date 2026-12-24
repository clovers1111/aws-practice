package clovers1111.awsweek2practice.order;

import clovers1111.awsweek2practice.domain.OrderConfirmationResponse;
import clovers1111.awsweek2practice.domain.S3UploadStatus;
import clovers1111.awsweek2practice.model.entity.AwsOrder;
import clovers1111.awsweek2practice.repository.OrderRepository;
import clovers1111.awsweek2practice.storage.S3StorageService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import software.amazon.awssdk.services.s3.model.HeadObjectResponse;

import java.util.Optional;

@Service
public class OrderConfirmationService  {

    private final OrderRepository orderRepository;
    private final S3StorageService s3StorageService;

    public OrderConfirmationService(OrderRepository orderRepository, S3StorageService s3StorageService) {
        this.orderRepository = orderRepository;
        this.s3StorageService = s3StorageService;
    }

    @Transactional
    public OrderConfirmationResponse checkS3Upload(String uuid) {

        // Check database first

        // Check s3

        final Optional<HeadObjectResponse> headObject = s3StorageService.getHeadObjectFromKey(uuid);

        if (headObject.isPresent()) {
            finalizeOrder(uuid);
            return OrderConfirmationResponse.UPLOADED();
        }
        return OrderConfirmationResponse.PENDING();
    }


    @Transactional
    // This is just hardcoded to mark as uploaded to test events.
    protected void finalizeOrder(String uuid) {
        final AwsOrder order = orderRepository.findById(uuid)
                .orElseThrow(EntityNotFoundException::new);
        order.setUploadStatus(S3UploadStatus.UPLOADED);
    }

}
