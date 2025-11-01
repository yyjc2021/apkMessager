package org.webrtc;

import p000X.QB5;

/* loaded from: classes10.dex */
public final class Environment implements AutoCloseable {
    public final long webrtcEnv;

    public Environment(String str) {
        this.webrtcEnv = nativeCreate(str);
    }

    public static QB5 builder() {
        return new QB5();
    }

    public static native long nativeCreate(String str);

    public static native void nativeFree(long j);

    @Override // java.lang.AutoCloseable
    public void close() {
        nativeFree(this.webrtcEnv);
    }

    public long ref() {
        return this.webrtcEnv;
    }
}
