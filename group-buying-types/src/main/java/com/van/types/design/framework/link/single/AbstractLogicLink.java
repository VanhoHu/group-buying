package com.van.types.design.framework.link.single;

// 抽象模板类，实现 ILogicLink 接口，默认提供链式连接逻辑和调用下一个节点的 next() 方法
// AbstractLogicLink 通过 next(...) 方法封装了调用下一个节点的逻辑，子类只需实现 apply(...) 方法，无需关心链的传递细节。
public abstract class AbstractLogicLink<T, D, R> implements ILogicLink<T, D, R> {

    private ILogicLink<T, D, R> next;

    // 返回当前节点的 下一个节点。
    @Override
    public ILogicLink<T, D, R> next() {
        return next;
    }

    // 设置当前节点的 下一个节点，并返回该节点，支持链式调用
    // 提供 链式构建语法，简化链的初始化。如：new AuthLink().appendNext(new PermissionLink()).appendNext(new BusinessLink());
    @Override
    public ILogicLink<T, D, R> appendNext(ILogicLink<T, D, R> next) {
        this.next = next;
        return next;
    }

    // 调用 下一个节点的 apply 方法，传递请求参数和上下文
    protected R next(T requestParameter, D dynamicContext) throws Exception {
        return next.apply(requestParameter, dynamicContext);
    }

}
