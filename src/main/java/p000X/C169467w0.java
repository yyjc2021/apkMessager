package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.7w0 */
/* loaded from: classes5.dex */
public final class C169467w0 {
    public C4AO A00;
    public InterfaceC880948m A01;
    public C4AO A02;
    public C4AO A03;
    public final C1Ae A04;
    public final C273418w A05 = C273518x.A00(16421);
    public final C273418w A06;

    public C169467w0(C1Ae c1Ae) {
        this.A04 = c1Ae;
        this.A06 = C273318u.A03(c1Ae.A00.A00, 65552);
    }

    public static final void A00(C169467w0 c169467w0) {
        InterfaceC880948m interfaceC880948m = c169467w0.A01;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        C4AO c4ao = c169467w0.A00;
        if (c4ao != null) {
            c4ao.cancel();
        }
        C4AO c4ao2 = c169467w0.A03;
        if (c4ao2 != null) {
            c4ao2.cancel();
        }
        C4AO c4ao3 = c169467w0.A02;
        if (c4ao3 != null) {
            c4ao3.cancel();
        }
        c169467w0.A00 = null;
        c169467w0.A02 = null;
    }

    public void A01(FbUserSession fbUserSession, E91 e91, String str, boolean z, boolean z2) {
        C24750yX.A0G(fbUserSession, 0);
        A00(this);
        if (!z && AbstractC18180ln.A0g(str) != null) {
            MailboxFeature mailboxFeature = (MailboxFeature) AbstractC93754aD.A0m(this.A04, fbUserSession, 66925);
            long j = Long.parseLong(str);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new LA5(3, j, mailboxFeature, mailboxFutureImplA04), false);
            this.A00 = (C4AO) mailboxFutureImplA04.addResultCallback(C273418w.A0E(this.A05), new C22414AlE(e91, this, 8));
            return;
        }
        InterfaceC76673fl interfaceC76673fl = this.A04.A00.A00;
        C37781kC c37781kC = (C37781kC) C1C7.A03(interfaceC76673fl, fbUserSession, 65700);
        MailboxFeature mailboxFeature2 = (MailboxFeature) C1C7.A03(interfaceC76673fl, fbUserSession, 66925);
        if (z2) {
            this.A03 = (C4AO) c37781kC.A06(str).addResultCallback(C273418w.A0E(this.A05), new C22414AlE(e91, this, 9));
            return;
        }
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(mailboxFeature2, 0);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
        C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P2, new C49638Nry(mailboxFeature2, mailboxFutureImplA042, str, 3), false);
        this.A02 = (C4AO) mailboxFutureImplA042.addResultCallback(C273418w.A0E(this.A05), new C22414AlE(e91, this, 10));
    }
}
