package com.facebook.messenger.plugins.mediauploadfailurenotifier;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;

/* loaded from: classes6.dex */
public abstract class Postmailbox {
    public MessengerSessionedMCPContext mAppContext;
    public AccountSession mPluginContext;

    public Postmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        this.mPluginContext = accountSession;
        this.mAppContext = messengerSessionedMCPContext;
    }

    /* renamed from: OrcaMediaUploadFailurePushNotificationIssuer_MsysMediaUploadFailureNotifierNotifyJNI */
    private void m175xad04c5b6(String str) {
        mo174x3246f6f(str);
    }

    public void OrcaMediaUploadFailureNotifierPluginExtensionsDestroy() {
        this.mPluginContext = null;
    }

    /* renamed from: OrcaMediaUploadFailurePushNotificationIssuer_MsysMediaUploadFailureNotifierNotify */
    public abstract void mo174x3246f6f(String str);
}
