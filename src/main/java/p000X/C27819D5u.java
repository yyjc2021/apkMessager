package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.Date;

/* renamed from: X.D5u */
/* loaded from: classes6.dex */
public final class C27819D5u {
    public static final void A00(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C119675ka c119675ka = (C119675ka) C1C7.A05(fbUserSession, 82000);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c119675ka, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        if (interfaceExecutorC879147rA0P.CtE(new C28286DTg(c119675ka, mailboxFutureImplA04, str, 3))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    public static final void A01(FbUserSession fbUserSession, String str, String str2, long j) {
        C24750yX.A0G(fbUserSession, 0);
        C119675ka c119675ka = (C119675ka) C1C7.A05(fbUserSession, 82000);
        String strValueOf = String.valueOf(j);
        long jA07 = AbstractC93734aB.A07(new Date().getTime());
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c119675ka, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        if (interfaceExecutorC879147rA0P.CtE(new C59022Tgt(c119675ka, mailboxFutureImplA04, strValueOf, str, str2, jA07))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }
}
