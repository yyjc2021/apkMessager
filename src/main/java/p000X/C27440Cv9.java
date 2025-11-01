package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Cv9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27440Cv9 {
    public final /* synthetic */ B4G A00;

    public C27440Cv9(B4G b4g) {
        this.A00 = b4g;
    }

    public void A00(long j, String str, boolean z, long j2) {
        String str2;
        String str3;
        C24750yX.A0G(str, 2);
        B4G b4g = this.A00;
        String string = b4g.requireArguments().getString("entry_point");
        if (string == null) {
            string = "";
        }
        C27619Cyk c27619Cyk = (C27619Cyk) C273418w.A0D(b4g.A06);
        FbUserSession fbUserSession = b4g.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C273418w.A0G(c27619Cyk.A00);
        int i = !z ? 1 : 0;
        DTT dtt = DTT.A00;
        C52742Wq c52742Wq = (C52742Wq) C1C7.A02(null, fbUserSession, 65699);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, dtt);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C59017Tgo(c52742Wq, mailboxFutureImplA06, string, i, j2, j), false);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(b4g.requireContext(), 67082);
        String strA0q = AbstractC22356AkH.A0q(b4g, str, z ? 2132020017 : 2132020019);
        C24750yX.A0C(strA0q);
        LithoView lithoView = b4g.A02;
        if (lithoView != null) {
            ((C93834aM) c271918dA0J.get()).A04(lithoView, AbstractC165627oS.A0o(b4g.A05), strA0q);
        }
        C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
        String strValueOf = String.valueOf(j2);
        if (z) {
            str2 = "chat_suggestion_approved";
            str3 = "approve_button";
        } else {
            str2 = "chat_suggestion_declined";
            str3 = "decline_button";
        }
        c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, strValueOf, null, null, null, str3, "chat_suggestion_queue", str2, "messenger", null, null));
    }
}
