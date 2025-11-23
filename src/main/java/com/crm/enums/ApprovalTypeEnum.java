package com.crm.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ApprovalTypeEnum {
    CONTRACT(0, "合同审核"),
    PAYMENT(1, "回款审核");

    @EnumValue // MyBatis-Plus映射注解
    private final int value;
    private final String name;

    // 新增枚举转换方法
    public static ApprovalTypeEnum getByValue(int value) {
        for (ApprovalTypeEnum type : values()) {
            if (type.value == value) {
                return type;
            }
        }
        return null;
    }

    public static String getNameByValue(int value) {
        ApprovalTypeEnum type = getByValue(value);
        return type != null ? type.name : "";
    }
}