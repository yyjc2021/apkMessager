package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Cyk */
/* loaded from: classes6.dex */
public final class C27619Cyk {
    public final C273418w A00 = C273318u.A00(82356);

    public final void A00(FbUserSession fbUserSession) {
        D3L d3l = (D3L) C273418w.A0D(this.A00);
        if (d3l.A01 != null) {
            C4GJ c4gjA0l = AbstractC22359AkK.A0l(fbUserSession);
            InterfaceC76223ei interfaceC76223ei = d3l.A01;
            C24750yX.A0K(interfaceC76223ei, "null cannot be cast to non-null type com.facebook.msys.mca.Mailbox.StoredProcedureChangedListener");
            AbstractC45281yp.A01(interfaceC76223ei, c4gjA0l);
        }
    }

    public final void A01(FbUserSession fbUserSession, long j) {
        D3L d3l = (D3L) C273418w.A0D(this.A00);
        d3l.A00 = j;
        C22463Am3 c22463Am3A00 = C22463Am3.A00(fbUserSession, d3l, 37);
        C22463Am3 c22463Am3A002 = C22463Am3.A00(fbUserSession, d3l, 38);
        C52742Wq c52742Wq = (C52742Wq) C1C7.A05(fbUserSession, 65699);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742Wq, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22463Am3A002);
        mailboxFutureImplA04.D4A(c22463Am3A00);
        if (interfaceExecutorC879147rA0P.CtE(new C59113TiQ(c52742Wq, mailboxFutureImplA06, mailboxFutureImplA04, 2, j))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
        mailboxFutureImplA06.cancel(false);
    }

    public final void A02(FbUserSession fbUserSession, Function0 function0) {
        C273418w.A0G(this.A00);
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 65699);
        C22388Ako c22388AkoA00 = C22388Ako.A00(function0, 47);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22388AkoA00);
        if (interfaceExecutorC879147rA0P.CtE(C22463Am3.A00(mailboxFeatureA0Z, mailboxFutureImplA06, 9))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
