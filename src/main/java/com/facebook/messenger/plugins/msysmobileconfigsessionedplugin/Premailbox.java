package com.facebook.messenger.plugins.msysmobileconfigsessionedplugin;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;

/* loaded from: classes3.dex */
public abstract class Premailbox {
    public MessengerSessionedMCPContext mAppContext;

    public Premailbox(MessengerSessionedMCPContext messengerSessionedMCPContext) {
        this.mAppContext = messengerSessionedMCPContext;
    }

    /* renamed from: MsysMobileConfigSessionedImpl_MCIMobileConfigExtensionSessionedGetBooleanJNI */
    private boolean m252xb6e40354(long j, boolean z) {
        return mo247x73914691(j, z);
    }

    /* renamed from: MsysMobileConfigSessionedImpl_MCIMobileConfigExtensionSessionedGetDoubleJNI */
    private double m253x299baa3d(long j, boolean z) {
        return mo248xcd583048(j, z);
    }

    /* renamed from: MsysMobileConfigSessionedImpl_MCIMobileConfigExtensionSessionedGetInt32JNI */
    private int m254xa62700ee(long j, boolean z) {
        return mo249x8b06bf37(j, z);
    }

    /* renamed from: MsysMobileConfigSessionedImpl_MCIMobileConfigExtensionSessionedGetInt64JNI */
    private long m255xa652302f(long j, boolean z) {
        return mo250x8b06bf96(j, z);
    }

    /* renamed from: MsysMobileConfigSessionedImpl_MCIMobileConfigExtensionSessionedGetStringJNI */
    private String m256x4e605dfd(long j, boolean z) {
        return mo251xe7361488(j, z);
    }

    /* renamed from: MsysMobileConfigSessionedImpl_MCIMobileConfigExtensionSessionedGetBoolean */
    public abstract boolean mo247x73914691(long j, boolean z);

    /* renamed from: MsysMobileConfigSessionedImpl_MCIMobileConfigExtensionSessionedGetDouble */
    public abstract double mo248xcd583048(long j, boolean z);

    /* renamed from: MsysMobileConfigSessionedImpl_MCIMobileConfigExtensionSessionedGetInt32 */
    public abstract int mo249x8b06bf37(long j, boolean z);

    /* renamed from: MsysMobileConfigSessionedImpl_MCIMobileConfigExtensionSessionedGetInt64 */
    public abstract long mo250x8b06bf96(long j, boolean z);

    /* renamed from: MsysMobileConfigSessionedImpl_MCIMobileConfigExtensionSessionedGetString */
    public abstract String mo251xe7361488(long j, boolean z);

    public abstract void MsysMobileConfigSessionedPluginPremailboxExtensionsDestroy();
}
