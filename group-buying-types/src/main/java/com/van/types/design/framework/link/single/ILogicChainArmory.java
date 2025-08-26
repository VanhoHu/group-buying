package com.van.types.design.framework.link.single;

// 责任链的骨架接口，定义链的连接方法, 聚焦于链的连接逻辑。
public interface ILogicChainArmory<T, D, R> {

    ILogicLink<T, D, R> next();

    ILogicLink<T, D, R> appendNext(ILogicLink<T, D, R> next);

}
