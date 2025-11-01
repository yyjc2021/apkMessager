package com.facebook.rtc.chatd;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;
import com.facebook.wamsys.wcp.MultiwayNotificationResult;
import com.facebook.wamsys.wcp.MultiwaySendResult;

/* loaded from: classes9.dex */
public abstract class Postmailbox {
    public MessengerSessionedMCPContext mAppContext;
    public AccountSession mPluginContext;

    public Postmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        this.mPluginContext = accountSession;
        this.mAppContext = messengerSessionedMCPContext;
    }

    /* renamed from: ChatDHandlerPluginPostMailboxImpl_MEMHandleInMultiwaySessionedNotificationJNI */
    private boolean m313x442b7ee1(MultiwayNotificationResult multiwayNotificationResult) {
        return mo311xd7f53e24(multiwayNotificationResult);
    }

    /* renamed from: ChatDHandlerPluginPostMailboxImpl_MEMMultiwayMessageSessionedHandlerJNI */
    private void m314x3c56d258(MultiwaySendResult multiwaySendResult, Object obj) {
        mo312x58d4760d(multiwaySendResult, obj);
    }

    public void ChatDHandlerPluginExtensionsDestroy() {
        this.mPluginContext = null;
    }

    /* renamed from: ChatDHandlerPluginPostMailboxImpl_MEMHandleInMultiwaySessionedNotification */
    public abstract boolean mo311xd7f53e24(MultiwayNotificationResult multiwayNotificationResult);

    /* renamed from: ChatDHandlerPluginPostMailboxImpl_MEMMultiwayMessageSessionedHandler */
    public abstract void mo312x58d4760d(MultiwaySendResult multiwaySendResult, Object obj);
}
