package com.mahzad.saga.order_service.service;

import com.mahzad.saga.order_service.dto.InventoryRequest;
import com.mahzad.saga.order_service.dto.OrderRequest;
import com.mahzad.saga.order_service.dto.PaymentRequest;
import com.mahzad.saga.order_service.dto.RefundRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Service
public class OrderService {
    private final RestClient paymentRestClient;
    private final RestClient inventoryRestClient;

    public  OrderService(RestClient paymentRestClient, RestClient inventoryRestClient) {
        this.paymentRestClient = paymentRestClient;
        this.inventoryRestClient = inventoryRestClient;
    }

    public String createOrder(OrderRequest orderRequest) {
        boolean paymentSuccess = false;
        try {
            paymentRestClient.post()
                    .uri("/payments")
                    .body(new PaymentRequest(orderRequest.productId(), orderRequest.amount()))
                    .retrieve()
                    .body(String.class);
            paymentSuccess = true;

            inventoryRestClient.post()
                    .uri("/inventory/reserve")
                    .body(new InventoryRequest(orderRequest.productId(), orderRequest.quantity()))
                    .retrieve()
                    .body(String.class);

            return "Order Created Successfully";
        }
        catch (RestClientException e) {
            System.out.println("Order failed: "+ e.getMessage());

            if(paymentSuccess){

                try {
                    paymentRestClient.post()
                            .uri("/payments/refund")
                            .body(new RefundRequest(orderRequest.productId(), orderRequest.amount()))
                            .retrieve()
                            .body(String.class);

                    return "Order Refund Successfully";
                }
                catch (RestClientException refundException) {
                    return "Order Refund Failed";
                }
            }
            return "Order failed, payment failed";
        }
    }
}
