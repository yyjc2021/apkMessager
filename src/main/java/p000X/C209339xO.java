package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.9xO */
/* loaded from: classes5.dex */
public final class C209339xO {
    public boolean A00;
    public boolean A01;
    public final C273418w A02 = C18N.A0L();

    public final void A00(FbUserSession fbUserSession, MailboxCallback mailboxCallback, String str, long j) {
        int iA04 = AbstractC93754aD.A04(fbUserSession, str, 0);
        SJ0 sj0 = (SJ0) C1C7.A05(fbUserSession, 68617);
        C187678sK c187678sK = new C187678sK(mailboxCallback, this, 15);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(sj0, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c187678sK);
        if (interfaceExecutorC879147rA0P.CtE(new C59117TiU(mailboxFutureImplA06, mailboxFutureImplA04, sj0, str, iA04, j))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
        mailboxFutureImplA06.cancel(false);
    }

    public final boolean A01() {
        return (this.A00 || C273418w.A0B(this.A02).Ac7(C1DM.A1C, false)) ? false : true;
    }
}
