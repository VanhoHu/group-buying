package com.van.types.design.framework.link.multiple.chain;

import com.van.types.design.framework.link.multiple.handler.ILogicHandler;

// 业务链路：按顺序调用链表中的每个处理器（ILogicHandler），直到某个处理器返回非空结果或遍历完成
public class BusinessLinkedList<T, D, R> extends LinkedList<ILogicHandler<T, D, R>> implements ILogicHandler<T, D, R> {

    public BusinessLinkedList(String name) {
        super(name);
    }

    @Override
    public R apply(T requestParameter, D dynamicContext) throws Exception {
        Node<ILogicHandler<T, D, R>> current = this.first;
        do {
            ILogicHandler<T, D, R> item = current.item;
            R apply = item.apply(requestParameter, dynamicContext);
            // 若某处理器返回非空结果，则立即返回该结果，停止后续处理。
            if (null != apply) return apply;

            current = current.next;
        } while (null != current);

        // 处理器均未返回结果，则返回 null
        return null;
    }
}
