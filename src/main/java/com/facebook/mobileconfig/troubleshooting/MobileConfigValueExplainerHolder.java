package com.facebook.mobileconfig.troubleshooting;

import com.facebook.jni.HybridData;
import com.facebook.mobileconfig.MobileConfigManagerHolderImpl;
import java.util.Set;
import p000X.C20050pB;
import p000X.C57658Ssf;

/* loaded from: classes11.dex */
public final class MobileConfigValueExplainerHolder {
    public static final C57658Ssf Companion = new C57658Ssf();
    public HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mobileconfigtroubleshooting-jni");
    }

    public static final native HybridData initHybrid(MobileConfigManagerHolderImpl mobileConfigManagerHolderImpl);

    public final native String getClientDrivenInfo(String str, Set set, int i);
}
