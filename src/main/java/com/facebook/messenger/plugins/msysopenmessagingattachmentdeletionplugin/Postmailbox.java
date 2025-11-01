package com.facebook.messenger.plugins.msysopenmessagingattachmentdeletionplugin;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class Postmailbox {
    public MessengerSessionedMCPContext mAppContext;
    public AccountSession mPluginContext;

    public Postmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        this.mPluginContext = accountSession;
        this.mAppContext = messengerSessionedMCPContext;
    }

    /* renamed from: MsysOpenMessagingAttachmentCleanupExtensionsImpl_MsysOpenMessagingAttachmentCleanupProxyDeleteAttachmentJNI */
    private void m272xdf2887f4(Map map) {
        mo271x980c05f1(map);
    }

    /* renamed from: MsysOpenMessagingAttachmentCleanupExtensionsImpl_MsysOpenMessagingAttachmentCleanupProxyDeleteAttachment */
    public abstract void mo271x980c05f1(Map map);

    public void MsysOpenMessagingAttachmentDeletionPluginExtensionsDestroy() {
        this.mPluginContext = null;
    }
}
