package com.escort.utils;

import com.escort.entity.OrderMain;
import com.escort.vo.OrderVO;
import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * VO转换工具类
 */
public class VoConvertUtil {

    /**
     * OrderMain转OrderVO
     *
     * @param orderMain 订单实体
     * @return 订单VO
     */
    public static OrderVO convertToOrderVO(OrderMain orderMain) {
        if (orderMain == null) {
            return null;
        }
        OrderVO orderVO = new OrderVO();
        BeanUtils.copyProperties(orderMain, orderVO);
        return orderVO;
    }

    /**
     * OrderMain列表转OrderVO列表
     *
     * @param orderMainList 订单实体列表
     * @return 订单VO列表
     */
    public static List<OrderVO> convertToOrderVOList(List<OrderMain> orderMainList) {
        if (orderMainList == null) {
            return null;
        }
        return orderMainList.stream()
                .map(VoConvertUtil::convertToOrderVO)
                .collect(Collectors.toList());
    }
}
