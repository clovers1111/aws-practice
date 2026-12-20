package clovers1111.awsweek2practice.order;

public interface OrderEventListener {
    void listenForOrder(String orderId);
}
