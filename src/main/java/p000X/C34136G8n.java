package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.G8n */
/* loaded from: classes7.dex */
public final class C34136G8n {
    public final C273418w A00 = AbstractC22354AkF.A0J();

    public final void A00(FbUserSession fbUserSession, MailboxCallback mailboxCallback, String str, long j) {
        C18P.A1I(fbUserSession, str);
        F7a f7a = new F7a(AbstractC22359AkK.A0l(fbUserSession));
        PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(this.A00).A00("529121621636450");
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = f7a.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new GxF(f7a, mailboxFutureImplA06, privacyContextA00, str, 0, j))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
