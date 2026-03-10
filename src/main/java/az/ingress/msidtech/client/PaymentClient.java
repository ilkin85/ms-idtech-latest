package az.ingress.msidtech.client;

import az.ingress.msidtech.dto.PaymentRequest;
import az.ingress.msidtech.dto.PaymentResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.cloud.openfeign.FeignClient;


@FeignClient(name = "payment-service", url = "${client.payment.url}")
public interface PaymentClient {

    @PostMapping("/api/v1/payments")
    PaymentResponse makePayment(PaymentRequest request);

}