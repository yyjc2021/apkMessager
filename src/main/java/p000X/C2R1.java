package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.2R1 */
/* loaded from: classes2.dex */
public final class C2R1 {
    public final C273418w A00;
    public volatile long A01;
    public volatile boolean A02;

    public C2R1(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 16585);
    }

    public final long A00() {
        boolean z = this.A02;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z) {
            return jCurrentTimeMillis;
        }
        long j = jCurrentTimeMillis - this.A01;
        L7B l7b = C1XD.A00;
        C1XD c1xd = new C1XD((C4GJ) C273418w.A0D(this.A00));
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c1xd);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new ECY(c1xd, mailboxFutureImplA04, 0));
        mailboxFutureImplA04.D4A(new C62232rt(this, 17));
        return j;
    }
}
