package com.crm.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ContractStatusEnum {
    INIT(0, "初始化"),
    APPROVING(1, "审核中"),
    APPROVED(2, "审核通过"),
    REJECTED(3, "审核未通过");

    @EnumValue // MyBatis-Plus映射注解
    private final Integer code;
    private final String desc;

    public static ContractStatusEnum fromCode(ContractStatusEnum code) {
        for (ContractStatusEnum status : values()) {
            if (status.code.equals(code)) {
                return status;
            }
        }
        return null;
    }
}