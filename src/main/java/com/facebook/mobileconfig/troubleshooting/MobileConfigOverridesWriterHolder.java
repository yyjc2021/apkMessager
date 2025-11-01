package com.facebook.mobileconfig.troubleshooting;

import com.facebook.jni.HybridData;
import com.facebook.mobileconfig.MobileConfigManagerHolderImpl;
import p000X.C20050pB;
import p000X.C57655Ssc;

/* loaded from: classes11.dex */
public final class MobileConfigOverridesWriterHolder {
    public static final C57655Ssc Companion = new C57655Ssc();
    public HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mobileconfigtroubleshooting-jni");
    }

    public static final native HybridData initHybrid(MobileConfigManagerHolderImpl mobileConfigManagerHolderImpl);

    public final native BisectHelperHolder getNewMCBisectHelper(BisectDefaultValuesProvider bisectDefaultValuesProvider);

    public final native String importOverridesFromBug(String str);

    public final native String importOverridesFromUser(String str);

    public final native String loadOverridesFromBugAndSaveResponse(String str);
}
