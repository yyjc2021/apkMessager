package com.facebook.mobileconfig.common;

import com.facebook.jni.HybridData;
import java.util.Map;
import p000X.C17950lL;
import p000X.C4DD;

/* loaded from: classes2.dex */
public class FBMobileConfigGlobalContextHolder implements C4DD {
    public static FBMobileConfigGlobalContextHolder instance;
    public final HybridData mHybridData = initHybrid();

    static {
        C17950lL.loadLibrary("mobileconfig-jni");
    }

    public static synchronized FBMobileConfigGlobalContextHolder getInstance(MobileConfigContextTracker mobileConfigContextTracker) {
        if (instance == null) {
            FBMobileConfigGlobalContextHolder fBMobileConfigGlobalContextHolder = new FBMobileConfigGlobalContextHolder();
            instance = fBMobileConfigGlobalContextHolder;
            fBMobileConfigGlobalContextHolder.setContextTracker(mobileConfigContextTracker);
        }
        return instance;
    }

    public static native HybridData initHybrid();

    private native void setContextTracker(MobileConfigContextTracker mobileConfigContextTracker);

    @Override // p000X.C4DD
    public native Map getContextData(int i, String str, long j);

    public native long getFirstAppInstallTime();

    public native String getFirstFullFetchCompleteTime(int i, String str);

    public native String getFirstFullFetchExtraInfo(int i, String str);

    public native String getFirstPartFetchCompleteTime(int i, String str);

    public native String getFirstPartFetchExtraInfo(int i, String str);

    public native String getFirstUserEnterSession();

    public native int getIsFirstUserEnterSession(String str);

    public native int getIsFullFetchComplete(int i, String str);

    public native int getIsPartFetchComplete(int i, String str);

    public native String getLastFullFetchCompVersion(int i, String str);

    public native String getLastPartFetchCompVersion(int i, String str);

    public native void onEnterSession(String str, int i);

    public native void onExitSession(String str);

    public native void onFirstAppInstall();

    public native void setCurrentVersion(String str);

    public native void setLastSavedVersion(String str);
}
