package com.van.types.design.framework.link.multiple.chain;

/**
 * 链接口：定义了一个链表的基本操作
 * @param <E>
 */
public interface ILink<E> {

    boolean add(E e);

    boolean addFirst(E e);

    boolean addLast(E e);

    boolean remove(Object o);

    E get(int index);

    void printLinkList();

}
