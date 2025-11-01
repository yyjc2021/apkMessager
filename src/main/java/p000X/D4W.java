package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes6.dex */
public final class D4W {
    public static final String A04 = D4W.class.getName();
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02 = C273518x.A00(16406);
    public final C273418w A03 = C273318u.A00(66216);

    public D4W(FbUserSession fbUserSession, Context context) {
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    public final void A00(Fragment fragment, String str, String str2) {
        C27248CrM c27248CrM = new C27248CrM(this.A01);
        C272118f.A01(68360);
        long j = Long.parseLong(str2);
        long j2 = Long.parseLong(str);
        boolean zA1X = C18N.A1X(C1CO.A03(), 72343368277108625L);
        C27314CsU c27314CsU = new C27314CsU(fragment, this, c27248CrM, str, str2);
        CB5 cb5 = c27248CrM.A01;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(cb5, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C28279DSz(mailboxFutureImplA04, cb5, j, j2, zA1X), false);
        C22388Ako.A04(mailboxFutureImplA04, c27314CsU, 138);
    }
}
