package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public final class AEH implements InterfaceC22002Adz {
    public FbUserSession A00;
    public C273418w A01;

    @Override // p000X.InterfaceC22002Adz
    public InterfaceC22001Ady CrC(String str, String str2, Function1 function1, long j) {
        C24750yX.A0G(str, 0);
        MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(this.A01);
        C187208rO c187208rO = new C187208rO(function1, 32);
        C22388Ako c22388Ako = new C22388Ako(function1, 133);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22388Ako);
        mailboxFutureImplA04.D4A(c187208rO);
        if (!interfaceExecutorC879147rA0P.CtE(new S0K(mailboxFeature, mailboxFutureImplA06, mailboxFutureImplA04, str2, str, 3, j))) {
            mailboxFutureImplA04.cancel(false);
            mailboxFutureImplA06.cancel(false);
        }
        return new AEG(new C5Qk(mailboxFutureImplA04, mailboxFutureImplA06));
    }
}
