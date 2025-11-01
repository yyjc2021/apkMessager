package com.facebook.msys.mcp.applicationinfoplugin;

import com.facebook.common.build.BuildConstants;
import com.mapbox.mapboxsdk.BuildConfig;
import p000X.C17890lF;

/* loaded from: classes2.dex */
public abstract class Sessionless {
    /* renamed from: MsysApplicationInfoImpl_MsysApplicationInfoCreateAppBuildNumberJNI */
    private String m287x37e83c36() {
        return String.valueOf(BuildConstants.A01());
    }

    private String MsysApplicationInfoImpl_MsysApplicationInfoCreateAppVersionJNI() {
        return BuildConfig.VERSION_NAME;
    }

    /* renamed from: MsysApplicationInfoImpl_MsysApplicationInfoCreateColdStartReasonJNI */
    private String m288x17e7de7c() {
        return null;
    }

    private String MsysApplicationInfoImpl_MsysApplicationInfoCreateDeviceIdJNI() {
        return null;
    }

    /* renamed from: MsysApplicationInfoImpl_MsysApplicationInfoCreateFamilyDeviceIdJNI */
    private String m289xf6a430b7() {
        return null;
    }

    private String MsysApplicationInfoImpl_MsysApplicationInfoCreateProcessNameJNI() {
        return C17890lF.A00().A00;
    }

    public abstract String MsysApplicationInfoImpl_MsysApplicationInfoCreateAppBuildNumber();

    public abstract String MsysApplicationInfoImpl_MsysApplicationInfoCreateAppVersion();

    public abstract String MsysApplicationInfoImpl_MsysApplicationInfoCreateColdStartReason();

    public abstract String MsysApplicationInfoImpl_MsysApplicationInfoCreateDeviceId();

    public abstract String MsysApplicationInfoImpl_MsysApplicationInfoCreateFamilyDeviceId();

    public abstract String MsysApplicationInfoImpl_MsysApplicationInfoCreateProcessName();
}
