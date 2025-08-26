package com.van.test.types.design.framework.link.single.logic;

import com.van.test.types.design.framework.link.single.factory.Rule01TradeRuleFactory;
import com.van.types.design.framework.link.single.AbstractLogicLink;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class RuleLogic101 extends AbstractLogicLink<String, Rule01TradeRuleFactory.DynamicContext, String> {
    @Override
    public String apply(String requestParameter, Rule01TradeRuleFactory.DynamicContext dynamicContext) throws Exception {
        log.info("link model01 RuleLogic101");

        return next(requestParameter, dynamicContext);

    }
}
