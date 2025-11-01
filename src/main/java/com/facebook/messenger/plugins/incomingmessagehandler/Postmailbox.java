package com.facebook.messenger.plugins.incomingmessagehandler;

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

    /* renamed from: OrcaIncomingMessageHandlerPlugin_ACTMegnitionIncomingMessageHandlingHandleJNI */
    private void m122x7fd63ec5(long j, long j2, long j3, long j4, byte[] bArr) {
        mo121x2d1128c0(j, j2, j3, j4, bArr);
    }

    public void OrcaIncomingMessageHandlerPluginExtensionsDestroy() {
        this.mPluginContext = null;
    }

    /* renamed from: OrcaIncomingMessageHandlerPlugin_ACTMegnitionIncomingMessageHandlingHandle */
    public abstract void mo121x2d1128c0(long j, long j2, long j3, long j4, byte[] bArr);
}
