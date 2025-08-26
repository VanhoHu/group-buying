package com.van.test.types.design.framework.link.single.factory;

import com.van.test.types.design.framework.link.single.logic.RuleLogic101;
import com.van.test.types.design.framework.link.single.logic.RuleLogic102;
import com.van.types.design.framework.link.single.ILogicLink;
import lombok.*;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class Rule01TradeRuleFactory {

    @Resource
    private RuleLogic101 ruleLogic101;
    @Resource
    private RuleLogic102 ruleLogic102;

    public ILogicLink<String, DynamicContext, String> openLogicLink() {
        ruleLogic101.appendNext(ruleLogic102);
        return ruleLogic101;
    }


    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class DynamicContext {
        private String age;
    }

}
