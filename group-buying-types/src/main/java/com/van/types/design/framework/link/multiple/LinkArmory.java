package com.van.types.design.framework.link.multiple;

import com.van.types.design.framework.link.multiple.chain.BusinessLinkedList;
import com.van.types.design.framework.link.multiple.handler.ILogicHandler;

/**
 * 链路装配：构建和管理责任链
 */
public class LinkArmory<T, D, R> {

    private final BusinessLinkedList<T, D, R> logicLink;

    /**
     * 接受链路名称 linkName 和可变数量的 ILogicHandler 实例，将它们依次添加到 logicLink 中，形成一个处理链。
     * @param linkName
     * @param logicHandlers
     */
    @SafeVarargs // @SafeVarargs 注解抑制泛型数组的类型安全警告
    public LinkArmory(String linkName, ILogicHandler<T, D, R>... logicHandlers) {
        logicLink = new BusinessLinkedList<>(linkName);
        for (ILogicHandler<T, D, R> logicHandler: logicHandlers){
            logicLink.add(logicHandler);
        }
    }

    public BusinessLinkedList<T, D, R> getLogicLink() {
        return logicLink;
    }
}
