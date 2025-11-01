package com.facebook.messenger.plugins.mediauploadfailurenotifier;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;
import java.util.concurrent.Executor;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.C1070751e;
import p000X.C18P;
import p000X.C22481AmL;
import p000X.C24750yX;
import p000X.C2AA;
import p000X.C2C3;
import p000X.C37771kB;
import p000X.EL1;

/* loaded from: classes6.dex */
public final class OrcaMediaUploadFailureNotifierPluginPostmailbox extends Postmailbox {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrcaMediaUploadFailureNotifierPluginPostmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(accountSession, messengerSessionedMCPContext);
        C18P.A1I(accountSession, messengerSessionedMCPContext);
    }

    @Override // com.facebook.messenger.plugins.mediauploadfailurenotifier.Postmailbox
    /* renamed from: OrcaMediaUploadFailurePushNotificationIssuer_MsysMediaUploadFailureNotifierNotify */
    public void mo174x3246f6f(String str) {
        C24750yX.A0G(str, 0);
        Executor executorA1F = AbstractC93734aB.A1F(16414);
        C1070751e c1070751eA02 = ((C37771kB) AbstractC29061Hl.A06(this.mAppContext.fbUserSession, 98354)).A02(null, str);
        C24750yX.A0G(c1070751eA02, 0);
        C2AA.A00(new EL1(new C22481AmL(str, this, 32), 13), new C2C3(c1070751eA02), executorA1F);
    }
}
