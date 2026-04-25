package com.escort.utils;

/**
 * 数据脱敏工具类
 */
public class DataMaskUtil {

    /**
     * 手机号脱敏：138****5678
     *
     * @param phone 手机号
     * @return 脱敏后的手机号
     */
    public static String maskPhone(String phone) {
        if (phone == null || phone.length() != 11) {
            return phone;
        }
        return phone.replaceAll("(\\d{3})\\d{4}(\\d{4})", "$1****$2");
    }

    /**
     * 身份证号脱敏：110101********1234
     *
     * @param idCard 身份证号
     * @return 脱敏后的身份证号
     */
    public static String maskIdCard(String idCard) {
        if (idCard == null || idCard.length() < 8) {
            return idCard;
        }
        // 保留前6位和后4位，中间用*代替
        return idCard.replaceAll("(\\d{6})\\d+(\\w{4})", "$1********$2");
    }

    /**
     * 姓名脱敏：张*、李**、欧阳**
     *
     * @param name 姓名
     * @return 脱敏后的姓名
     */
    public static String maskName(String name) {
        if (name == null || name.isEmpty()) {
            return name;
        }
        if (name.length() == 1) {
            return "*";
        }
        if (name.length() == 2) {
            return name.charAt(0) + "*";
        }
        // 三个字及以上，保留首尾，中间用*代替
        return name.charAt(0) + "**" + name.charAt(name.length() - 1);
    }

    /**
     * 邮箱脱敏：abc***@example.com
     *
     * @param email 邮箱
     * @return 脱敏后的邮箱
     */
    public static String maskEmail(String email) {
        if (email == null || !email.contains("@")) {
            return email;
        }
        String[] parts = email.split("@");
        String username = parts[0];
        String domain = parts[1];

        if (username.length() <= 2) {
            return username + "***@" + domain;
        }
        return username.substring(0, 2) + "***@" + domain;
    }
}
