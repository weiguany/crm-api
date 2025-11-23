package com.crm.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ApprovalStatusEnum {
    INIT(0, "初始化"),
    AGREE(1, "同意"),
    REJECT(2, "拒绝");

    @EnumValue // MyBatis-Plus映射注解
    private final int value;
    private final String name;

    // 新增枚举转换方法
    public static ApprovalStatusEnum getByValue(int value) {
        for (ApprovalStatusEnum status : values()) {
            if (status.value == value) {
                return status;
            }
        }
        return null;
    }

    public static String getNameByValue(int value) {
        ApprovalStatusEnum status = getByValue(value);
        return status != null ? status.name : "";
    }
}