package com.crm.query;

import com.crm.common.model.Query;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
// 假设 Query 是一个已存在的父类，需确保正确导入
public class LeadQuery extends Query {

    // 搜索名称，使用 @Schema 注解描述该字段在接口文档中的说明
    @Schema(description = "搜索名称")
    private String name;

    // 跟进状态，@Schema 描述字段含义
    @Schema(description = "跟进状态")
    private Integer followStatus;

    // 线索状态，@Schema 描述字段含义
    @Schema(description = "线索状态")
    private Integer status;
}