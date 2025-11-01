package com.facebook.wearable.common.comms.rtc.hera.video.core;

import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC50863Ofy;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class RefCountDelegate implements RefCounted {
    public final AtomicInteger refCount = AbstractC50863Ofy.A18(1);
    public final Runnable releaseCallback;

    public RefCountDelegate(Runnable runnable) {
        this.releaseCallback = runnable;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.RefCounted
    public void release() {
        Runnable runnable;
        int iDecrementAndGet = this.refCount.decrementAndGet();
        if (iDecrementAndGet < 0) {
            throw AnonymousClass001.A0P("release() called on an object with refcount < 1");
        }
        if (iDecrementAndGet != 0 || (runnable = this.releaseCallback) == null) {
            return;
        }
        runnable.run();
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.RefCounted
    public void retain() {
        if (this.refCount.incrementAndGet() < 2) {
            throw AnonymousClass001.A0P("retain() called on an object with refcount < 1");
        }
    }

    public boolean safeRetain() {
        int i;
        do {
            i = this.refCount.get();
            if (i == 0) {
                return false;
            }
        } while (!this.refCount.weakCompareAndSet(i, i + 1));
        return true;
    }
}
