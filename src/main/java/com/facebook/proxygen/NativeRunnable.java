package com.facebook.proxygen;

import p000X.C0DX;

/* loaded from: classes2.dex */
public class NativeRunnable extends NativeHandleImpl implements Runnable {
    public native void close();

    public void finalize() {
        int iA03 = C0DX.A03(-1202878750);
        try {
            close();
            C0DX.A09(-793733174, iA03);
        } catch (Throwable th) {
            C0DX.A09(1283126462, iA03);
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public native void run();
}
