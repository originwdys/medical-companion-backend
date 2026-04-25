package com.escort.service;

import com.escort.entity.Rating;

public interface RatingService {
    Rating createRating(Long userId, Long orderId, Integer score, String content, String tags);

    Rating getByOrderId(Long userId, Long orderId);
}
