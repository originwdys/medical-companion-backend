package com.escort.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.escort.entity.OrderMain;
import com.escort.entity.Rating;
import com.escort.enums.OrderStatusEnum;
import com.escort.enums.ResultCodeEnum;
import com.escort.exception.BizException;
import com.escort.mapper.OrderMainMapper;
import com.escort.mapper.RatingMapper;
import com.escort.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RatingServiceImpl implements RatingService {

    @Autowired
    private RatingMapper ratingMapper;
    @Autowired
    private OrderMainMapper orderMainMapper;

    @Override
    @Transactional
    public Rating createRating(Long userId, Long orderId, Integer score, String content, String tags) {
        OrderMain order = orderMainMapper.selectById(orderId);
        if (order == null) {
            throw new BizException(ResultCodeEnum.NOT_FOUND, "订单不存在");
        }
        if (!order.getUserId().equals(userId)) {
            throw new BizException(ResultCodeEnum.FORBIDDEN, "无权评价该订单");
        }
        if (order.getStatus() != OrderStatusEnum.FINISHED.getCode()) {
            throw new BizException(ResultCodeEnum.BIZ_ERROR, "订单未完成，不能评价");
        }

        Rating existing = ratingMapper.selectOne(Wrappers.<Rating>lambdaQuery().eq(Rating::getOrderId, orderId));
        if (existing != null) {
            throw new BizException(ResultCodeEnum.BIZ_ERROR, "该订单已评价");
        }

        Rating rating = Rating.builder()
                .orderId(orderId)
                .userId(userId)
                .score(score)
                .content(content)
                .tags(tags)
                .build();
        ratingMapper.insert(rating);
        return rating;
    }

    @Override
    public Rating getByOrderId(Long userId, Long orderId) {
        OrderMain order = orderMainMapper.selectById(orderId);
        if (order == null) {
            throw new BizException(ResultCodeEnum.NOT_FOUND, "订单不存在");
        }
        if (!order.getUserId().equals(userId)) {
            throw new BizException(ResultCodeEnum.FORBIDDEN, "无权查看该订单评价");
        }
        return ratingMapper.selectOne(Wrappers.<Rating>lambdaQuery().eq(Rating::getOrderId, orderId));
    }
}
