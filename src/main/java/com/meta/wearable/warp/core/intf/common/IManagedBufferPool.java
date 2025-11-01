package com.meta.wearable.warp.core.intf.common;

import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public interface IManagedBufferPool {

    /* loaded from: classes10.dex */
    public abstract class IManagedBuffer implements AutoCloseable {
        @Override // java.lang.AutoCloseable
        public void close() {
            dispose();
        }

        public final Object consume(Function1 function1) {
            C24750yX.A0G(function1, 0);
            try {
                Object objInvoke = function1.invoke(getBuffer());
                close();
                return objInvoke;
            } finally {
            }
        }

        public abstract void dispose();

        public abstract ByteBuffer getBuffer();

        public abstract int getLimit();

        public abstract void setLimit(int i);
    }

    IManagedBuffer poll(long j);

    IManagedBuffer poll(long j, TimeUnit timeUnit);
}
