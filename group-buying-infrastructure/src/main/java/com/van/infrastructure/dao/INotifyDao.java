package com.van.infrastructure.dao;

import com.van.infrastructure.dao.po.NotifyTaskPO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface INotifyDao {

    void insert(NotifyTaskPO notifyTask);

}
