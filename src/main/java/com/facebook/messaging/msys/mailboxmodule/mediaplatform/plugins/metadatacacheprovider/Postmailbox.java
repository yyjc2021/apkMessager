package com.facebook.messaging.msys.mailboxmodule.mediaplatform.plugins.metadatacacheprovider;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;

/* loaded from: classes5.dex */
public abstract class Postmailbox {
    public MessengerSessionedMCPContext mAppContext;
    public AccountSession mPluginContext;

    public Postmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        this.mPluginContext = accountSession;
        this.mAppContext = messengerSessionedMCPContext;
    }

    /* renamed from: TamMediaMetadataCacheProviderPlugin_TamMediaMetadataCacheCheckExistJNI */
    private boolean m92x36636493(Number number) {
        return mo93xcbe485b2(number);
    }

    public void TamMediaMetadataCacheProviderPluginExtensionsDestroy() {
        this.mPluginContext = null;
    }

    /* renamed from: TamMediaMetadataCacheProviderPlugin_TamMediaMetadataCacheCheckExist */
    public abstract boolean mo93xcbe485b2(Number number);
}
