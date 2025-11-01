package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes7.dex */
public final class GCU {
    public final C273418w A01 = AbstractC22354AkF.A0J();
    public final C22G A00 = (C22G) C272118f.A01(67682);
    public final C273418w A02 = C273518x.A00(82554);

    @NeverInline
    public final MutableLiveData A00(FbUserSession fbUserSession, int i, long j) {
        C24750yX.A0G(fbUserSession, 0);
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        ((C52742Wq) C1C7.A05(fbUserSession, 65699)).A0K(EDK.A01(mutableLiveDataA0A, this, 11), false, i, j);
        return mutableLiveDataA0A;
    }

    public final void A01(FbUserSession fbUserSession, CLR clr, Integer num, List list, long j) {
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 65699);
        int iOrdinal = clr.ordinal();
        String strA00 = iOrdinal != 10 ? iOrdinal != 2 ? "" : "messenger_community_messaging:channel_header_invite_button" : AbstractC50862Ofx.A00(1);
        PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(this.A01).A00("353464328990974");
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        if (interfaceExecutorC879147rA0P.CtE(new C35655Gxe(mailboxFeatureA0Z, privacyContextA00, list, num, mailboxFutureImplA04, strA00, 0, j))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }
}
