package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;

/* loaded from: classes6.dex */
public final class D3L {
    public long A00;
    public InterfaceC76223ei A01;
    public final C273418w A03 = AbstractC22354AkF.A0F();
    public final C273418w A04 = AbstractC22354AkF.A0J();
    public final MutableLiveData A02 = AbstractC22352AkD.A0A();

    public static final void A00(FbUserSession fbUserSession, D3L d3l) {
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 65699);
        long j = d3l.A00;
        PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(d3l.A04).A00("3308304936092619");
        C22388Ako c22388AkoA00 = C22388Ako.A00(d3l, 48);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22388AkoA00);
        if (interfaceExecutorC879147rARm.CtE(new C35646Gwv(13, j, privacyContextA00, mailboxFeature, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
