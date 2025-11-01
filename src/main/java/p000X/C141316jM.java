package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6jM */
/* loaded from: classes4.dex */
public final class C141316jM {
    public C141326jN A00;
    public final InterfaceC76223ei A01;
    public final C4GJ A02;
    public final C0K4 A03;
    public final FbUserSession A04;

    public C141316jM(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A04 = fbUserSession;
        this.A02 = (C4GJ) C1C7.A02(null, fbUserSession, 16585);
        this.A03 = AnonymousClass016.A01(new C186568qF(this, 13));
        this.A01 = new C187388rh(this, 0);
    }

    public final void A00(Function1 function1) {
        MailboxFeature mailboxFeature = (MailboxFeature) this.A03.getValue();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C22414AlE(mailboxFeature, mailboxFutureImpl, 0))) {
            mailboxFutureImpl.cancel(false);
        }
        mailboxFutureImpl.addResultCallback(new C187358rd(function1, 0));
    }
}
