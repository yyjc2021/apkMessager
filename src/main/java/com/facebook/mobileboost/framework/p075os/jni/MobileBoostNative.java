package com.facebook.mobileboost.framework.p075os.jni;

import p000X.C18960nH;
import p000X.C20050pB;

/* loaded from: classes.dex */
public class MobileBoostNative {
    public static boolean sNativeLibLoaded;

    public static native boolean enableLicmFix(boolean z);

    static {
        try {
            sNativeLibLoaded = C20050pB.loadLibrary("fb_mboost");
        } catch (UnsatisfiedLinkError e) {
            C18960nH.A0I("MobileBoostJNI", "Failed to load MobileBoostNative lib.", e);
            sNativeLibLoaded = false;
        }
    }
}
