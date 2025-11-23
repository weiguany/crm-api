package com.crm.service;

import com.crm.common.result.PageResult;
import com.crm.entity.FollowUp;
import com.crm.entity.Lead;
import com.baomidou.mybatisplus.extension.service.IService;
import com.crm.query.IdQuery;
import com.crm.query.LeadQuery;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author crm
 * @since 2025-10-12
 */
public interface LeadService extends IService<Lead> {

    /**
     * 线索列表
     * @param query 查询条件对象，包含如名称、跟进状态等查询参数
     * @return 分页结果对象，包含线索数据及分页信息
     */
    PageResult<Lead> getPage(LeadQuery query);

    /**
     * 新增/修改线索
     * @param lead 线索实体对象，包含新增或修改的线索数据
     */
    void saveOrEdit(Lead lead);

    /**
     * 跟进线索
     * @param followUp
     */
    void followLead(FollowUp followUp);

    /**
     * 线索转化成客户
     * @param idQuery
     */
    void convertToCustomer(IdQuery idQuery);


}
