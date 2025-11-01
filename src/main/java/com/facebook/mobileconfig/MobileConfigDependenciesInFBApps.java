package com.facebook.mobileconfig;

import android.content.res.AssetManager;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.jni.HybridData;
import com.facebook.mobileconfig.common.FBMobileConfigGlobalContextHolder;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.facebook.xanalytics.XAnalyticsHolder;
import com.mapbox.mapboxsdk.BuildConfig;
import java.io.File;
import java.util.Map;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class MobileConfigDependenciesInFBApps {
    public static final MobileConfigDependenciesInFBApps $redex_init_class = null;
    public final HybridData mHybridData;
    public TigonServiceHolder mTigonServiceHolder;

    static {
        C20050pB.loadLibrary("mobileconfig-jni");
    }

    public MobileConfigDependenciesInFBApps(AndroidAsyncExecutorFactory androidAsyncExecutorFactory, TigonServiceHolder tigonServiceHolder, boolean z, XAnalyticsHolder xAnalyticsHolder) {
        this.mHybridData = initHybrid(null, tigonServiceHolder, z, xAnalyticsHolder);
        this.mTigonServiceHolder = tigonServiceHolder;
    }

    private native MobileConfigManagerHolderImpl createManagerInternal(String str, String str2, String str3, String str4, int i, String str5, AssetManager assetManager, boolean z, MobileConfigManagerParamsHolder mobileConfigManagerParamsHolder, Map map, MobileConfigCxxPerfLogger mobileConfigCxxPerfLogger, FBMobileConfigGlobalContextHolder fBMobileConfigGlobalContextHolder);

    public static native HybridData initHybrid(AndroidAsyncExecutorFactory androidAsyncExecutorFactory, TigonServiceHolder tigonServiceHolder, boolean z, XAnalyticsHolder xAnalyticsHolder);

    public static native boolean setNetworkServiceInternal(MobileConfigManagerHolderImpl mobileConfigManagerHolderImpl, TigonServiceHolder tigonServiceHolder, boolean z);

    public MobileConfigManagerHolderImpl createManager(File file, String str, String str2, String str3, int i, String str4, AssetManager assetManager, boolean z, MobileConfigManagerParamsHolder mobileConfigManagerParamsHolder, Map map, MobileConfigCxxPerfLogger mobileConfigCxxPerfLogger, FBMobileConfigGlobalContextHolder fBMobileConfigGlobalContextHolder) {
        MobileConfigManagerHolderImpl mobileConfigManagerHolderImplCreateManagerInternal = createManagerInternal(file.getPath(), BuildConfig.VERSION_NAME, str2, str3, i, "", assetManager, z, mobileConfigManagerParamsHolder, map, mobileConfigCxxPerfLogger, fBMobileConfigGlobalContextHolder);
        if (mobileConfigManagerHolderImplCreateManagerInternal != null && mobileConfigManagerHolderImplCreateManagerInternal.isValid()) {
            mobileConfigManagerHolderImplCreateManagerInternal.mDataDirPath = file.getAbsolutePath();
            mobileConfigManagerHolderImplCreateManagerInternal.mHasSessionId = str3.isEmpty() ? false : true;
        }
        return mobileConfigManagerHolderImplCreateManagerInternal;
    }
}
