package com.van.infrastructure.adapter.repository;

import com.van.domain.activity.adapter.repository.IActivityRepository;
import com.van.domain.activity.model.valobj.DiscountTypeEnum;
import com.van.domain.activity.model.valobj.GroupBuyActivityDiscountVO;
import com.van.domain.activity.model.valobj.SCSkuActivityVO;
import com.van.domain.activity.model.valobj.SkuVO;
import com.van.infrastructure.dao.IGroupBuyActivityDao;
import com.van.infrastructure.dao.IGroupBuyDiscountDao;
import com.van.infrastructure.dao.ISCSkuActivityDao;
import com.van.infrastructure.dao.ISkuDao;
import com.van.infrastructure.dao.po.GroupBuyActivityPO;
import com.van.infrastructure.dao.po.GroupBuyDiscountPO;
import com.van.infrastructure.dao.po.SCSkuActivityPO;
import com.van.infrastructure.dao.po.SkuPO;
import com.van.infrastructure.dcc.DCCService;
import com.van.infrastructure.redis.IRedisService;
import org.redisson.api.RBitSet;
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
    @Resource
    private ISCSkuActivityDao skuActivityDao;

    @Resource
    private IRedisService redisService;
    @Resource
    private DCCService dccService;


    @Override
    public GroupBuyActivityDiscountVO queryGroupBuyActivityDiscountVO(Long activityId) {
        // 根据activityId获取GroupBuyActivity活动对象
        GroupBuyActivityPO activity = groupBuyActivityDao.queryValidActivityByActivityId(activityId);
        if (null == activity) return null;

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
        if (null == sku) return null;
        return SkuVO.builder()
                .goodsId(sku.getGoodsId())
                .goodsName(sku.getGoodsName())
                .originalPrice(sku.getOriginalPrice())
                .build();
    }

    @Override
    public SCSkuActivityVO querySCSkuActivityBySCGoodsId(String source, String channel, String goodsId) {
        SCSkuActivityPO scSkuActivityReq = new SCSkuActivityPO();
        scSkuActivityReq.setSource(source);
        scSkuActivityReq.setChannel(channel);
        scSkuActivityReq.setGoodsId(goodsId);

        SCSkuActivityPO scSkuActivity = skuActivityDao.querySCSkuActivityBySCGoodsId(scSkuActivityReq);
        if (null == scSkuActivity) return null;

        return SCSkuActivityVO.builder()
                .source(scSkuActivity.getSource())
                .chanel(scSkuActivity.getChannel())
                .activityId(scSkuActivity.getActivityId())
                .goodsId(scSkuActivity.getGoodsId())
                .build();
    }

    @Override
    public boolean isUserInTagRange(String userId, String tagId) {
        RBitSet bitSet = redisService.getBitSet(tagId);
        if (!bitSet.isExists()) return true;
        // 判断用户是否存在人群中
        return bitSet.get(redisService.getIndexFromUserId(userId));

    }

    @Override
    public boolean downgradeSwitch() {
        return dccService.isDowngradeSwitch();
    }

    @Override
    public boolean cutRange(String userId) {
        return dccService.isCutRange(userId);
    }


}
