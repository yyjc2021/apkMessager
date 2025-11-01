package com.google.common.collect;

import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Queue;
import p000X.C0RU;

/* loaded from: classes3.dex */
public final class EvictingQueue<E> extends ForwardingQueue<E> implements Serializable, Serializable {
    public static final long serialVersionUID = 0;
    public final Queue delegate;
    public final int maxSize;

    @NeverInline
    public EvictingQueue(int maxSize) {
        boolean z = maxSize >= 0;
        if (!z) {
            Preconditions.checkArgument(z, "maxSize (%s) must >= 0", maxSize);
            throw C0RU.createAndThrow();
        }
        this.delegate = new ArrayDeque(maxSize);
        this.maxSize = maxSize;
    }

    public Object element() {
        return this.delegate.element();
    }

    public boolean offer(Object e) {
        return add(e);
    }

    public Object peek() {
        return this.delegate.peek();
    }

    public Object poll() {
        return this.delegate.poll();
    }

    public Object remove() {
        return this.delegate.remove();
    }

    public EvictingQueue() {
    }
}
