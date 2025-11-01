package com.facebook.messenger.plugins.disappearingmessage;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;

/* loaded from: classes7.dex */
public abstract class Postmailbox {
    public MessengerSessionedMCPContext mAppContext;
    public AccountSession mPluginContext;

    public Postmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        this.mPluginContext = accountSession;
        this.mAppContext = messengerSessionedMCPContext;
    }

    /* renamed from: TamDisappearingMessageExperimentConfigProviderPostmailboxImpl_TamIsDisappearingMessageOccamSupportEnabledJNI */
    private boolean m107x3dd1e7f9(boolean z, boolean z2) {
        return mo106x22152c0c(z, z2);
    }

    public void DisappearingMessageExperimentPluginExtensionsDestroy() {
        this.mPluginContext = null;
    }

    /* renamed from: TamDisappearingMessageExperimentConfigProviderPostmailboxImpl_TamIsDisappearingMessageOccamSupportEnabled */
    public abstract boolean mo106x22152c0c(boolean z, boolean z2);
}
