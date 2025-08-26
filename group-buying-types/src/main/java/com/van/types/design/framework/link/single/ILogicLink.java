package com.van.types.design.framework.link.single;

// 责任链的节点接口，继承 ILogicChainArmory，并定义核心处理方法 apply()，聚焦于单个节点的处理逻辑。
public interface ILogicLink<T, D, R> extends ILogicChainArmory<T, D, R>{

    R apply(T requestParameter, D dynamicContext) throws Exception;

}
