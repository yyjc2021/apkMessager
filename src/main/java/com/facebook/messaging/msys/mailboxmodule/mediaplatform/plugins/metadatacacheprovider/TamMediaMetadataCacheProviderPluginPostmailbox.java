package com.facebook.messaging.msys.mailboxmodule.mediaplatform.plugins.metadatacacheprovider;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;
import p000X.C189428w8;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C9HM;

/* loaded from: classes5.dex */
public final class TamMediaMetadataCacheProviderPluginPostmailbox extends Postmailbox {
    public final AccountSession pluginContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TamMediaMetadataCacheProviderPluginPostmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(accountSession, messengerSessionedMCPContext);
        C18P.A1I(accountSession, messengerSessionedMCPContext);
        this.pluginContext = accountSession;
    }

    @Override // com.facebook.messaging.msys.mailboxmodule.mediaplatform.plugins.metadatacacheprovider.Postmailbox
    /* renamed from: TamMediaMetadataCacheProviderPlugin_TamMediaMetadataCacheCheckExist */
    public boolean mo93xcbe485b2(Number number) {
        C24750yX.A0G(number, 0);
        String facebookUserID = this.pluginContext.getAuthData().getFacebookUserID();
        if (facebookUserID != null) {
            return C189428w8.A00.A00(new C9HM(facebookUserID, number.longValue())) != null;
        }
        return false;
    }

    public final AccountSession getPluginContext() {
        return this.pluginContext;
    }
}
