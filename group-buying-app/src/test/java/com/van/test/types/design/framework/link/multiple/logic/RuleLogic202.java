package com.van.test.types.design.framework.link.multiple.logic;

import com.van.test.types.design.framework.link.multiple.factory.Rule02TradeRuleFactory;
import com.van.types.design.framework.link.multiple.handler.ILogicHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class RuleLogic202 implements ILogicHandler<String, Rule02TradeRuleFactory.DynamicContext, XxxResponse> {
    public XxxResponse apply(String requestParameter, Rule02TradeRuleFactory.DynamicContext dynamicContext) throws Exception{

        log.info("link multiple RuleLogic202");

        return new XxxResponse("hello, this is the end！");
    }
}
