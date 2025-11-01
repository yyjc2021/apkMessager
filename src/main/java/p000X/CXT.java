package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes6.dex */
public final class CXT {
    public int A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public G7k A05;
    public C26972Cma A06;

    public final void A00() {
        FbUserSession fbUserSession = this.A01;
        CAr cAr = (CAr) C273418w.A0D(this.A04);
        C273418w.A0G(this.A03);
        int iA08 = C18N.A08(C1CO.A0B(fbUserSession, 0), 36603463643241295L);
        int i = EnumC36231hP.A0G.msysDbValue;
        C22388Ako c22388AkoA00 = C22388Ako.A00(this, 107);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(cAr, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22388AkoA00);
        if (interfaceExecutorC879147rA0P.CtE(new C28272DSs(cAr, mailboxFutureImplA06, iA08, i))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
