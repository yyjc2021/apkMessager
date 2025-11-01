package com.facebook.messaging.megnition.plugins.mps;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;
import p000X.AbstractC44812L6r;
import p000X.C0K8;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C47211MeK;
import p000X.C476427v;
import p000X.C49298Nld;

/* loaded from: classes9.dex */
public final class OrcaMPSPersistenceNotifierPluginPostmailbox extends Postmailbox {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = AbstractC44812L6r.A1b(OrcaMPSPersistenceNotifierPluginPostmailbox.class, "eventBus", "getEventBus()Lcom/facebook/eventbus/EventBus;");
    public static final C47211MeK Companion = new C47211MeK();

    @Deprecated
    public static final String TAG = "OrcaMPSPersistenceNotifierPluginPostmailbox";
    public final C273418w eventBus$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrcaMPSPersistenceNotifierPluginPostmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(accountSession, messengerSessionedMCPContext);
        C18P.A1I(accountSession, messengerSessionedMCPContext);
        this.eventBus$delegate = C273518x.A00(67668);
    }

    private final C476427v getEventBus() {
        return (C476427v) C273418w.A0D(this.eventBus$delegate);
    }

    @Override // com.facebook.messaging.megnition.plugins.mps.Postmailbox
    public void OrcaMPSPersistenceNotifierPlugin_PostPersistNewMessage(String str, String str2) {
        C24750yX.A0I(str, str2);
        getEventBus().A03(new C49298Nld());
    }
}
