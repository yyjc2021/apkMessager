package com.facebook.advancedcryptotransport.plugins.reinstalldataprovider.msg;

/* loaded from: classes2.dex */
public abstract class Sessionless {
    /* renamed from: MEMReinstallDataProviderImpl_MEMReinstallDataProviderAppIsReinstalledJNI */
    private int m50x4ac7252a(String str, String str2) {
        return mo47xa187647b(str, str2);
    }

    /* renamed from: MEMReinstallDataProviderImpl_MEMReinstallDataProviderIsRegistrationIDChangedJNI */
    private boolean m51x454d6d8e(String str, String str2) {
        return mo48x6e289697(str, str2);
    }

    /* renamed from: MEMReinstallDataProviderImpl_MEMReinstallDataProviderRecordFreshInstallJNI */
    private boolean m52xc05fc8a8(String str, String str2, String str3) {
        return mo49x9fc7a1bd(str, str2, str3);
    }

    /* renamed from: MEMReinstallDataProviderImpl_MEMReinstallDataProviderAppIsReinstalled */
    public abstract int mo47xa187647b(String str, String str2);

    /* renamed from: MEMReinstallDataProviderImpl_MEMReinstallDataProviderIsRegistrationIDChanged */
    public abstract boolean mo48x6e289697(String str, String str2);

    /* renamed from: MEMReinstallDataProviderImpl_MEMReinstallDataProviderRecordFreshInstall */
    public abstract boolean mo49x9fc7a1bd(String str, String str2, String str3);
}
