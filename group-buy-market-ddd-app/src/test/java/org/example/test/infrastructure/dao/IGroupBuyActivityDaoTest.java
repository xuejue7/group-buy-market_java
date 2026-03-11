package org.example.test.infrastructure.dao;

import com.alibaba.fastjson.JSON;

import lombok.extern.slf4j.Slf4j;
import org.example.infrastructure.dao.po.IGroupBuyActivity;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.example.infrastructure.dao.IGroupBuyActivityDao;

import javax.annotation.Resource;
import java.util.List;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class IGroupBuyActivityDaoTest {
    @Resource
    private IGroupBuyActivityDao groupBuyActivityDao;

    @Test
    public void test_queryGroupBuyActivityList(){
        List<IGroupBuyActivity> iGroupBuyActivities = groupBuyActivityDao.queryGroupBuyActivityList();
        log.info("测试结果:{}",JSON.toJSONString(iGroupBuyActivities));
    }
}
