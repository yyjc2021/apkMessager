package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N15 {
    public boolean A00;
    public final int A01;
    public final Context A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C46859MTf A08;
    public final LCT A09;
    public final User A0A;
    public final FbUserSession A0B;

    public N15(Context context, FbUserSession fbUserSession, User user, int i) {
        this.A02 = context;
        this.A0A = user;
        this.A01 = i;
        this.A0B = fbUserSession;
        this.A04 = C273318u.A01(context, 147796);
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 16585);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 99117);
        C273418w.A0G(this.A04);
        C46859MTf c46859MTf = new C46859MTf();
        c46859MTf.A01 = fbUserSession;
        c46859MTf.A00 = i;
        c46859MTf.A02 = ECG.A0O(context);
        String strA0f = C18O.A0f(context, user.A0a.A03(), c46859MTf.A00 == 0 ? 2132023522 : 2132034830);
        C24750yX.A0F(strA0f);
        c46859MTf.A03 = strA0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A08 = c46859MTf;
        this.A03 = AbstractC93734aB.A0W();
        this.A06 = C273518x.A00(68574);
        this.A09 = new LCT(this);
    }

    public final void A00() {
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A07);
        long jA0B = AbstractC22358AkJ.A0B(this.A0A);
        int i = this.A01;
        PrivacyContext privacyContextA00 = ((C48272Au) C273418w.A0D(this.A06)).A00("335567417973647");
        L8H l8h = new L8H(this, 3);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, l8h);
        if (interfaceExecutorC879147rARm.CtE(new NsG(i, 4, jA0B, mailboxFutureImplA06, privacyContextA00, mailboxFeatureA0Z))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
