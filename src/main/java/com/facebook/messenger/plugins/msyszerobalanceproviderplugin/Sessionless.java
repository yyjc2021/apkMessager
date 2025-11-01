package com.facebook.messenger.plugins.msyszerobalanceproviderplugin;

import com.facebook.messenger.mcp.sessionlesscontext.MessengerSessionlessMCPContext;

/* loaded from: classes4.dex */
public abstract class Sessionless {
    public MessengerSessionlessMCPContext mSessionlessAppContext;

    public Sessionless(MessengerSessionlessMCPContext messengerSessionlessMCPContext) {
        this.mSessionlessAppContext = messengerSessionlessMCPContext;
    }

    /* renamed from: MsysZeroBalanceProviderPluginImpl_MsysZeroBalanceProviderCopyZeroBalanceStateJNI */
    private String m275xc6984315() {
        return mo273xec960670();
    }

    /* renamed from: MsysZeroBalanceProviderPluginImpl_MsysZeroBalanceProviderIsZeroBalanceJNI */
    private boolean m276x3c9009b9() {
        return mo274xfc20624c();
    }

    /* renamed from: MsysZeroBalanceProviderPluginImpl_MsysZeroBalanceProviderCopyZeroBalanceState */
    public abstract String mo273xec960670();

    /* renamed from: MsysZeroBalanceProviderPluginImpl_MsysZeroBalanceProviderIsZeroBalance */
    public abstract boolean mo274xfc20624c();
}
