package com.escort.service;

import java.util.Map;

public interface PaymentService {
    Map<String, Object> createPayment(Long userId, Long orderId);

    boolean handleNotify(String orderNo, String payNo, String rawData);
}
