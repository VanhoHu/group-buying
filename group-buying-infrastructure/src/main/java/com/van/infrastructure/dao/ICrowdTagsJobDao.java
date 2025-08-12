package com.van.infrastructure.dao;

import com.van.infrastructure.dao.po.CrowdTagsJobPO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ICrowdTagsJobDao {

    CrowdTagsJobPO queryCrowdTagsJob(CrowdTagsJobPO crowdTagsJobReq);

}
