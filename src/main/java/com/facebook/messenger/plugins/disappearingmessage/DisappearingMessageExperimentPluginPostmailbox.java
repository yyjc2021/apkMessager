package com.facebook.messenger.plugins.disappearingmessage;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C18N;
import p000X.C18P;
import p000X.C1DO;
import p000X.C273418w;
import p000X.C33455Fpu;
import p000X.InterfaceC90164Io;

/* loaded from: classes7.dex */
public final class DisappearingMessageExperimentPluginPostmailbox extends Postmailbox {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(DisappearingMessageExperimentPluginPostmailbox.class, "sessionedMobileConfig", "getSessionedMobileConfig()Lcom/facebook/mobileconfig/factory/module/UserIdMetaConfig;")};
    public static final C33455Fpu Companion = new C33455Fpu();
    public static final long EPHEMERALITY_TYPE_SEND_BASED = 1;
    public static final String TAG = "DisappearingMessageExperimentPluginPostmailbox";
    public final C273418w sessionedMobileConfig$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisappearingMessageExperimentPluginPostmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(accountSession, messengerSessionedMCPContext);
        C18P.A1I(accountSession, messengerSessionedMCPContext);
        this.sessionedMobileConfig$delegate = AbstractC93734aB.A0b();
    }

    private final InterfaceC90164Io getSessionedMobileConfig() {
        return AbstractC93744aC.A0L(this.sessionedMobileConfig$delegate);
    }

    @Override // com.facebook.messenger.plugins.disappearingmessage.Postmailbox
    /* renamed from: TamDisappearingMessageExperimentConfigProviderPostmailboxImpl_TamIsDisappearingMessageOccamSupportEnabled */
    public boolean mo106x22152c0c(boolean z, boolean z2) {
        return C18N.A1V(z2 ? C1DO.A09 : C1DO.A0A, AbstractC93744aC.A0L(this.sessionedMobileConfig$delegate), 36320670111580883L);
    }
}
