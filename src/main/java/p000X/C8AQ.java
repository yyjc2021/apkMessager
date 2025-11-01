package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.8AQ */
/* loaded from: classes5.dex */
public final class C8AQ {
    public C4AO A00;
    public C4AO A01;

    public void A00(FbUserSession fbUserSession, InterfaceC22145AgV interfaceC22145AgV, long j) {
        C4AO c4ao = this.A00;
        if (c4ao != null) {
            c4ao.cancel();
        }
        C4AO c4ao2 = this.A01;
        if (c4ao2 != null) {
            c4ao2.cancel();
        }
        this.A00 = null;
        this.A01 = null;
        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A02(null, fbUserSession, 66926);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new LA5(2, j, mailboxFeature, mailboxFutureImplA04), false);
        this.A00 = (C4AO) mailboxFutureImplA04.addResultCallback(new DT0(2, j, fbUserSession, this, interfaceC22145AgV));
    }
}
