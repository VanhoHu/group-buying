package com.van.test.infrastracture.dao;

import com.alibaba.fastjson.JSON;
import com.van.infrastructure.dao.IGroupBuyActivityDao;
import com.van.infrastructure.dao.IGroupBuyDiscountDao;
import com.van.infrastructure.dao.po.GroupBuyActivityPO;
import com.van.infrastructure.dao.po.GroupBuyDiscountPO;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;
import java.util.List;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class DaoAvailableTest {

    @Resource
    private IGroupBuyActivityDao groupBuyActivityDao;
    @Resource
    private IGroupBuyDiscountDao groupBuyDiscountDao;

    @Test
    public void testDao1() {
        List<GroupBuyActivityPO> list1 = groupBuyActivityDao.queryGroupBuyActivityList();
        log.info("测试结果:{}", JSON.toJSONString(list1));


    }

    @Test
    public void testDao2() {
        List<GroupBuyDiscountPO> list2 = groupBuyDiscountDao.queryGroupBuyDiscountList();
        log.info("测试结果:{}", JSON.toJSONString(list2));
    }
}
