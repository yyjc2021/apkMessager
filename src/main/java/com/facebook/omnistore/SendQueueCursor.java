package com.facebook.omnistore;

import com.facebook.jni.HybridData;
import java.io.Closeable;
import java.nio.ByteBuffer;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class SendQueueCursor implements Closeable {
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("omnistore");
    }

    public SendQueueCursor(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public native void close();

    public native long getClientVersionId();

    public native long getEnqueueTimestampMs();

    public native String getQueueName();

    public native long getSendAttempts();

    public native long getStoredProcedureId();

    public native ByteBuffer getStoredProcedureParams();

    public native String getUniqueKey();

    public native boolean step();
}
