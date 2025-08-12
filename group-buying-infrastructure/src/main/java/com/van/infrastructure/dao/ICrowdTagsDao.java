package com.van.infrastructure.dao;

import com.van.infrastructure.dao.po.CrowdTagsPO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ICrowdTagsDao {

    void updateCrowdTagsStatistics(CrowdTagsPO crowdTagsReq);

}
