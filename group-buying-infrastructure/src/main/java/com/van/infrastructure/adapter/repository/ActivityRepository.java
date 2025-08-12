package com.van.infrastructure.adapter.repository;

import com.van.domain.activity.adapter.repository.IActivityRepository;
import com.van.domain.activity.model.valobj.DiscountTypeEnum;
import com.van.domain.activity.model.valobj.GroupBuyActivityDiscountVO;
import com.van.domain.activity.model.valobj.SkuVO;
import com.van.infrastructure.dao.IGroupBuyActivityDao;
import com.van.infrastructure.dao.IGroupBuyDiscountDao;
import com.van.infrastructure.dao.ISkuDao;
import com.van.infrastructure.dao.po.GroupBuyActivityPO;
import com.van.infrastructure.dao.po.GroupBuyDiscountPO;
import com.van.infrastructure.dao.po.SkuPO;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;

@Repository
public class ActivityRepository implements IActivityRepository {

    @Resource
    private ISkuDao skuDao;
    @Resource
    private IGroupBuyActivityDao groupBuyActivityDao;
    @Resource
    private IGroupBuyDiscountDao groupBuyDiscountDao;

    @Override
    public GroupBuyActivityDiscountVO queryGroupBuyActivityDiscountVO(String source, String channel) {
        // 根据source、channe来查询配置中最新的有效活动
        GroupBuyActivityPO groupBuyActivityReq = new GroupBuyActivityPO();
        groupBuyActivityReq.setSource(source);
        groupBuyActivityReq.setChannel(channel);
        GroupBuyActivityPO activity = groupBuyActivityDao.queryValidActivity(groupBuyActivityReq);

        // 根据得到的折扣ID，查询折扣配置
        String discountId = activity.getDiscountId();
        GroupBuyDiscountPO discountInfo = groupBuyDiscountDao.queryDiscountInfoByDiscountId(discountId);

        // 拼装groupBuyDiscount
        GroupBuyActivityDiscountVO.GroupBuyDiscount groupBuyDiscount = GroupBuyActivityDiscountVO.GroupBuyDiscount.builder()
                .discountName(discountInfo.getDiscountName())
                .discountDesc(discountInfo.getDiscountDesc())
                .discountType(DiscountTypeEnum.get(discountInfo.getDiscountType()))
                .marketPlan(discountInfo.getMarketPlan())
                .marketExpr(discountInfo.getMarketExpr())
                .tagId(discountInfo.getTagId())
                .build();

        return GroupBuyActivityDiscountVO.builder()
                .activityId(activity.getActivityId())
                .activityName(activity.getActivityName())
                .source(activity.getSource())
                .channel(activity.getChannel())
                .goodsId(activity.getGoodsId())
                .groupBuyDiscount(groupBuyDiscount)
                .groupType(activity.getGroupType())
                .takeLimitCount(activity.getTakeLimitCount())
                .target(activity.getTarget())
                .validTime(activity.getValidTime())
                .status(activity.getStatus())
                .startTime(activity.getStartTime())
                .endTime(activity.getEndTime())
                .tagId(activity.getTagId())
                .tagScope(activity.getTagScope())
                .build();
    }

    @Override
    public SkuVO querySkuByGoodsId(String goodsId) {
        SkuPO sku = skuDao.querySkuByGoodsId(goodsId);
        return SkuVO.builder()
                .goodsId(sku.getGoodsId())
                .goodsName(sku.getGoodsName())
                .originalPrice(sku.getOriginalPrice())
                .build();
    }
}
