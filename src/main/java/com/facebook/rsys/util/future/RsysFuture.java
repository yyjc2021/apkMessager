package com.facebook.rsys.util.future;

import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC62992t9;
import p000X.C20050pB;
import p000X.C203709lm;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class RsysFuture extends AbstractC62992t9 {
    public static final C203709lm Companion = new C203709lm();
    public NativeHolder mNativeHolder = initNativeHolder();

    static {
        C20050pB.loadLibrary("rsysfuture");
    }

    public final native NativeHolder initNativeHolder();

    @Override // p000X.AbstractC62992t9
    public void interruptTask() {
        requestStop();
    }

    public final native void requestStop();

    @Override // p000X.AbstractC62992t9
    public boolean setException(Throwable th) {
        C24750yX.A0G(th, 0);
        return super.setException(th);
    }
}
