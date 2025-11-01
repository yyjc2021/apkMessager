package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.2Wo */
/* loaded from: classes2.dex */
public final class C52722Wo {
    public C52732Wp A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final InterfaceC76223ei A05;

    public C52722Wo(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 16585);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 65699);
        this.A04 = C273518x.A00(68574);
        this.A05 = new C62622sW(this, 2);
    }

    public final void A00(C52732Wp c52732Wp) {
        if (this.A00 == null && c52732Wp != null) {
            AbstractC45281yp.A00(this.A05, (C4GJ) this.A03.A00.get());
            this.A00 = c52732Wp;
        }
        MailboxFeature mailboxFeature = (MailboxFeature) this.A02.A00.get();
        PrivacyContext privacyContextA00 = ((C48272Au) this.A04.A00.get()).A00("951388345621219");
        C62232rt c62232rt = new C62232rt(c52732Wp, 2);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(c62232rt);
        if (interfaceExecutorC879147rARm.CtE(new C62942t2(0, mailboxFutureImpl, mailboxFeature, privacyContextA00))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
    }
}
