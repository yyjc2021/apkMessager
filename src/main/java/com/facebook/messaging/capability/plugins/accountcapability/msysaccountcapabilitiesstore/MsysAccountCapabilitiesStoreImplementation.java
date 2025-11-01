package com.facebook.messaging.capability.plugins.accountcapability.msysaccountcapabilitiesstore;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC62092re;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C30260EFn;
import p000X.C34401dt;
import p000X.C34N;
import p000X.C35681Gye;
import p000X.ECr;
import p000X.InterfaceC76223ei;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes2.dex */
public final class MsysAccountCapabilitiesStoreImplementation {
    public long A00;
    public C34N A01;
    public C34401dt A02;
    public final FbUserSession A03;
    public final InterfaceC76223ei A04;

    @NeverInline
    public MsysAccountCapabilitiesStoreImplementation(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A04 = new C30260EFn(this, 0);
    }

    public final void A00(C34401dt c34401dt) {
        if (this.A02 == null && c34401dt != null) {
            this.A02 = c34401dt;
        }
        C34N c34n = this.A01;
        if (c34n == null) {
            C24750yX.A0O("mailboxAccountInformation");
            throw C0RU.createAndThrow();
        }
        long j = this.A00;
        ECr eCr = new ECr(this, 13);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c34n.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCr);
        if (interfaceExecutorC879147rARm.CtE(new C35681Gye(0, j, c34n, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
