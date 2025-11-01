package com.facebook.messaging.msys.advancedcrypto.mobileconfig;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;

/* loaded from: classes3.dex */
public abstract class Premailbox {
    public MessengerSessionedMCPContext mAppContext;

    public Premailbox(MessengerSessionedMCPContext messengerSessionedMCPContext) {
        this.mAppContext = messengerSessionedMCPContext;
    }

    /* renamed from: MEMMobileConfigPlatformMessengerAndroidImpl_MEMMobileConfigPlatformCopyStringJNI */
    private String m86x89d47c0a(int i, String str, boolean z) {
        return mo80x98f4799b(i, str, z);
    }

    /* renamed from: MEMMobileConfigPlatformMessengerAndroidImpl_MEMMobileConfigPlatformGetBooleanJNI */
    private boolean m87xb9e5187e(int i, boolean z, boolean z2) {
        return mo81x10fa51a7(i, z, z2);
    }

    /* renamed from: MEMMobileConfigPlatformMessengerAndroidImpl_MEMMobileConfigPlatformGetDoubleJNI */
    private double m88x10ee47d3(int i, double d, boolean z) {
        return mo82xfbb66a72(i, d, z);
    }

    /* renamed from: MEMMobileConfigPlatformMessengerAndroidImpl_MEMMobileConfigPlatformGetInt32JNI */
    private int m89xb5df5898(int i, int i2, boolean z) {
        return mo83x844397cd(i, i2, z);
    }

    /* renamed from: MEMMobileConfigPlatformMessengerAndroidImpl_MEMMobileConfigPlatformGetInt64JNI */
    private long m90xb60a87d9(int i, long j, boolean z) {
        return mo84x8443982c(i, j, z);
    }

    /* renamed from: MEMMobileConfigPlatformMessengerAndroidImpl_MEMMobileConfigPlatformCopyString */
    public abstract String mo80x98f4799b(int i, String str, boolean z);

    /* renamed from: MEMMobileConfigPlatformMessengerAndroidImpl_MEMMobileConfigPlatformGetBoolean */
    public abstract boolean mo81x10fa51a7(int i, boolean z, boolean z2);

    /* renamed from: MEMMobileConfigPlatformMessengerAndroidImpl_MEMMobileConfigPlatformGetDouble */
    public abstract double mo82xfbb66a72(int i, double d, boolean z);

    /* renamed from: MEMMobileConfigPlatformMessengerAndroidImpl_MEMMobileConfigPlatformGetInt32 */
    public abstract int mo83x844397cd(int i, int i2, boolean z);

    /* renamed from: MEMMobileConfigPlatformMessengerAndroidImpl_MEMMobileConfigPlatformGetInt64 */
    public abstract long mo84x8443982c(int i, long j, boolean z);

    /* renamed from: MEMMobileConfigPlatformMessengerAndroidPluginPremailboxExtensionsDestroy */
    public abstract void mo85x6a698dda();
}
