package com.facebook.messenger.plugins.MsysExperimentPlugin;

import com.facebook.messenger.mcp.sessionlesscontext.MessengerSessionlessMCPContext;

/* loaded from: classes2.dex */
public abstract class Sessionless {
    public MessengerSessionlessMCPContext mSessionlessAppContext;

    public Sessionless(MessengerSessionlessMCPContext messengerSessionlessMCPContext) {
        this.mSessionlessAppContext = messengerSessionlessMCPContext;
    }

    /* renamed from: MsysExperimentPluginImpl_MsysExperimentMCIDatabaseHealthSamplingRateJNI */
    private int m99x901a23a0(int i, boolean z) {
        return mo98xb24be9c5(i, z);
    }

    private boolean MsysExperimentPluginImpl_MsysExperimentUseComputeMD5V2JNI(boolean z, boolean z2) {
        return true;
    }

    /* renamed from: MsysExperimentPluginImpl_MsysExperimentMCIDatabaseHealthSamplingRate */
    public abstract int mo98xb24be9c5(int i, boolean z);

    public abstract boolean MsysExperimentPluginImpl_MsysExperimentUseComputeMD5V2(boolean z, boolean z2);
}
