package com.van.infrastructure.adapter.repository;

import com.van.domain.tag.adapter.repository.ITagRepository;
import com.van.domain.tag.model.entity.CrowdTagsJobEntity;
import com.van.infrastructure.dao.ICrowdTagsDao;
import com.van.infrastructure.dao.ICrowdTagsDetailDao;
import com.van.infrastructure.dao.ICrowdTagsJobDao;
import com.van.infrastructure.dao.po.CrowdTagsDetailPO;
import com.van.infrastructure.dao.po.CrowdTagsJobPO;
import com.van.infrastructure.dao.po.CrowdTagsPO;
import com.van.infrastructure.redis.IRedisService;
import org.redisson.api.RBitSet;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;

@Repository
public class TagRepository implements ITagRepository{

    @Resource
    private ICrowdTagsDao crowdTagsDao;
    @Resource
    private ICrowdTagsDetailDao crowdTagsDetailDao;
    @Resource
    private ICrowdTagsJobDao crowdTagsJobDao;

    @Resource
    private IRedisService redisService;


    @Override
    public CrowdTagsJobEntity queryCrowdTagsJobEntity(String tagId, String batchId) {
        CrowdTagsJobPO crowdTagsJobReq = new CrowdTagsJobPO();
        crowdTagsJobReq.setTagId(tagId);
        crowdTagsJobReq.setBatchId(batchId);

        CrowdTagsJobPO crowdTagsJobRes = crowdTagsJobDao.queryCrowdTagsJob(crowdTagsJobReq);
        if (null == crowdTagsJobRes) return null;

        return CrowdTagsJobEntity.builder()
                .tagType(crowdTagsJobRes.getTagType())
                .tagRule(crowdTagsJobRes.getTagRule())
                .statStartTime(crowdTagsJobRes.getStatStartTime())
                .statEndTime(crowdTagsJobRes.getStatEndTime())
                .build();

    }

    /**
     * 将用户ID与标签ID关联，记录用户属于某个标签，并同步更新数据库和 Redis 位图（Bitmap）。
     * @param tagId
     * @param userId
     */
    @Override
    public void addCrowdTagsUserId(String tagId, String userId) {
        CrowdTagsDetailPO crowdTagsDetailReq = new CrowdTagsDetailPO();
        crowdTagsDetailReq.setTagId(tagId);
        crowdTagsDetailReq.setUserId(userId);

        try {
            // 将用户与标签的关联关系保存到数据库
            crowdTagsDetailDao.addCrowdTagsUserId(crowdTagsDetailReq);

            //  获取与 tagId 关联的位图
            RBitSet bitSet = redisService.getBitSet(tagId);
            // 将 userId 映射到位图的索引位置，并将该位设置为 true（表示用户属于该标签）。
            bitSet.set(redisService.getIndexFromUserId(userId), true);
        } catch (DuplicateKeyException ignore) {
            // 忽略唯一索引冲突
        }

    }

    @Override
    public void updateCrowdTagsStatistics(String tagId, int count) {
        CrowdTagsPO crowdTagsReq = new CrowdTagsPO();
        crowdTagsReq.setTagId(tagId);
        crowdTagsReq.setStatistics(count);

        crowdTagsDao.updateCrowdTagsStatistics(crowdTagsReq);

    }
}
