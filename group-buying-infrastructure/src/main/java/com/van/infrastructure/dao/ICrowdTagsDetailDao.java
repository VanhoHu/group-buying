package com.van.infrastructure.dao;

import com.van.infrastructure.dao.po.CrowdTagsDetailPO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ICrowdTagsDetailDao {

    void addCrowdTagsUserId(CrowdTagsDetailPO crowdTagsDetailReq);

}
