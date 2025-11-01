package com.facebook.proxygen;

import p000X.C0DX;

/* loaded from: classes2.dex */
public class EventBase extends NativeHandleImpl {
    public long mJniEnv;

    public EventBase() {
        init();
    }

    private native void close();

    private native void init();

    public void finalize() {
        int iA03 = C0DX.A03(65408226);
        try {
            close();
            C0DX.A09(1160770876, iA03);
        } catch (Throwable th) {
            C0DX.A09(-611237107, iA03);
            throw th;
        }
    }

    public native void loopForever();

    public native void runInThread(Runnable runnable);

    public native void terminate();
}
