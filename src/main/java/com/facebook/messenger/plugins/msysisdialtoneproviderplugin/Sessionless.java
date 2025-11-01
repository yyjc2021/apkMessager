package com.facebook.messenger.plugins.msysisdialtoneproviderplugin;

import com.facebook.messenger.mcp.sessionlesscontext.MessengerSessionlessMCPContext;

/* loaded from: classes2.dex */
public abstract class Sessionless {
    public MessengerSessionlessMCPContext mSessionlessAppContext;

    public Sessionless(MessengerSessionlessMCPContext messengerSessionlessMCPContext) {
        this.mSessionlessAppContext = messengerSessionlessMCPContext;
    }

    /* renamed from: MsysIsDialtoneProviderPluginImpl_MsysIsDialtoneProviderIsDialtoneJNI */
    private boolean m236xc07151ed() {
        return mo235x433b2698();
    }

    /* renamed from: MsysIsDialtoneProviderPluginImpl_MsysIsDialtoneProviderIsDialtone */
    public abstract boolean mo235x433b2698();
}
