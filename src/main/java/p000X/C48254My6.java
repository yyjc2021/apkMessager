package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.My6 */
/* loaded from: classes9.dex */
public final class C48254My6 {
    public final C22G A00 = (C22G) C272118f.A01(67682);

    public final void A00(FbUserSession fbUserSession, long j, long j2, long j3) {
        C24750yX.A0G(fbUserSession, 0);
        MutableLiveData mutableLiveData = new MutableLiveData();
        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A05(fbUserSession, 65699);
        L7P l7p = new L7P(mutableLiveData, this, 8);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, l7p);
        if (interfaceExecutorC879147rA0P.CtE(new DTC(0, j, j2, j3, mailboxFeature, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
