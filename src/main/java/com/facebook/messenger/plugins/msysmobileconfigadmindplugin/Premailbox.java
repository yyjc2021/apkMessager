package com.facebook.messenger.plugins.msysmobileconfigadmindplugin;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;

/* loaded from: classes9.dex */
public abstract class Premailbox {
    public MessengerSessionedMCPContext mAppContext;

    public Premailbox(MessengerSessionedMCPContext messengerSessionedMCPContext) {
        this.mAppContext = messengerSessionedMCPContext;
    }

    /* renamed from: MsysMobileConfigAdminIdImpl_MCIMobileConfigExtensionAdminIdGetBooleanJNI */
    private boolean m242xfa94b66a(long j, boolean z) {
        return mo237x3cc55b3b(j, z);
    }

    /* renamed from: MsysMobileConfigAdminIdImpl_MCIMobileConfigExtensionAdminIdGetDoubleJNI */
    private double m243x761d3c67(long j, boolean z) {
        return mo238xe459de5e(j, z);
    }

    /* renamed from: MsysMobileConfigAdminIdImpl_MCIMobileConfigExtensionAdminIdGetInt32JNI */
    private int m244x3758184(long j, boolean z) {
        return mo239x28abf661(j, z);
    }

    /* renamed from: MsysMobileConfigAdminIdImpl_MCIMobileConfigExtensionAdminIdGetInt64JNI */
    private long m245x3a0b0c5(long j, boolean z) {
        return mo240x28abf6c0(j, z);
    }

    /* renamed from: MsysMobileConfigAdminIdImpl_MCIMobileConfigExtensionAdminIdGetStringJNI */
    private String m246x9ae1f027(long j, boolean z) {
        return mo241xfe37c29e(j, z);
    }

    /* renamed from: MsysMobileConfigAdminIdImpl_MCIMobileConfigExtensionAdminIdGetBoolean */
    public abstract boolean mo237x3cc55b3b(long j, boolean z);

    /* renamed from: MsysMobileConfigAdminIdImpl_MCIMobileConfigExtensionAdminIdGetDouble */
    public abstract double mo238xe459de5e(long j, boolean z);

    /* renamed from: MsysMobileConfigAdminIdImpl_MCIMobileConfigExtensionAdminIdGetInt32 */
    public abstract int mo239x28abf661(long j, boolean z);

    /* renamed from: MsysMobileConfigAdminIdImpl_MCIMobileConfigExtensionAdminIdGetInt64 */
    public abstract long mo240x28abf6c0(long j, boolean z);

    /* renamed from: MsysMobileConfigAdminIdImpl_MCIMobileConfigExtensionAdminIdGetString */
    public abstract String mo241xfe37c29e(long j, boolean z);

    public abstract void MsysMobileConfigAdminIdPluginPremailboxExtensionsDestroy();
}
