package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;

/* loaded from: classes6.dex */
public final class Cx1 {
    public InterfaceC76223ei A00;
    public final C273418w A03 = AbstractC22354AkF.A0F();
    public final MutableLiveData A01 = AbstractC22352AkD.A0A();
    public final C273418w A04 = AbstractC22354AkF.A0J();
    public final C273418w A02 = C273318u.A00(83049);

    public final void A00(FbUserSession fbUserSession, long j) {
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 65699);
        PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(this.A04).A00("347118707389453");
        DT2 dt2 = new DT2(4, j, this, fbUserSession, mailboxFeatureA0Z);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, dt2);
        if (interfaceExecutorC879147rA0P.CtE(new C35646Gwv(9, j, privacyContextA00, mailboxFeatureA0Z, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
