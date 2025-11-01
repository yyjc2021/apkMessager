package com.facebook.common.jniexecutors;

import com.facebook.jni.HybridData;
import p000X.AbstractC10760Rg;
import p000X.C02M;
import p000X.C17950lL;
import p000X.InterfaceC08400Fb;

/* loaded from: classes3.dex */
public class NativeRunnable implements Runnable, InterfaceC08400Fb {
    public HybridData mHybridData;
    public volatile String mNativeExecutor;

    static {
        C17950lL.loadLibrary("jniexecutors");
    }

    public NativeRunnable(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    private native void nativeRun();

    @Override // p000X.C0M5
    public Object getInnerRunnable() {
        return this;
    }

    @Override // p000X.InterfaceC08400Fb
    public String getRunnableName() {
        String str = this.mNativeExecutor;
        return str == null ? "NativeRunnable" : AbstractC10760Rg.A0Z("NativeRunnable - ", str);
    }

    @Override // java.lang.Runnable
    public void run() {
        C02M.A07("%s", this, -693752208);
        try {
            nativeRun();
            C02M.A00(-291915969);
        } catch (Throwable th) {
            C02M.A00(570492259);
            throw th;
        }
    }

    public String toString() {
        return getRunnableName();
    }
}
