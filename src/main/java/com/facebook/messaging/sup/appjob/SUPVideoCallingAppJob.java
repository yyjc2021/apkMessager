package com.facebook.messaging.sup.appjob;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import p000X.AbstractC93744aC;

/* loaded from: classes7.dex */
public final class SUPVideoCallingAppJob {
    public static final ReentrantLock A01 = new ReentrantLock();
    public static final AtomicBoolean A00 = AbstractC93744aC.A10();

    public static final void A00() {
        ReentrantLock reentrantLock = A01;
        reentrantLock.lock();
        try {
            A00.compareAndSet(false, true);
        } finally {
            reentrantLock.unlock();
        }
    }
}
