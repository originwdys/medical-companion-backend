package com.escort.utils;

import com.escort.entity.OrderMain;
import com.escort.entity.Patient;
import com.escort.vo.OrderVO;
import com.escort.vo.PatientVO;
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

    /**
     * Patient转PatientVO
     *
     * @param patient 就诊人实体
     * @return 就诊人VO
     */
    public static PatientVO convertToPatientVO(Patient patient) {
        if (patient == null) {
            return null;
        }
        PatientVO patientVO = new PatientVO();
        BeanUtils.copyProperties(patient, patientVO);

        // 应用数据脱敏
        patientVO.setPhone(DataMaskUtil.maskPhone(patient.getPhone()));
        patientVO.setIdCard(DataMaskUtil.maskIdCard(patient.getIdCard()));

        return patientVO;
    }

    /**
     * Patient列表转PatientVO列表
     *
     * @param patientList 就诊人实体列表
     * @return 就诊人VO列表
     */
    public static List<PatientVO> convertToPatientVOList(List<Patient> patientList) {
        if (patientList == null) {
            return null;
        }
        return patientList.stream()
                .map(VoConvertUtil::convertToPatientVO)
                .collect(Collectors.toList());
    }
}
