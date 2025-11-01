package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5nQ */
/* loaded from: classes4.dex */
public final class C121225nQ {
    public final C273418w A01;
    public final String A03;
    public final C273418w A02 = C273518x.A00(65663);
    public final C273418w A00 = C273518x.A00(131160);

    public C121225nQ(FbUserSession fbUserSession, String str) {
        this.A03 = str;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 98887);
    }

    public static final void A00(C121225nQ c121225nQ) {
        C18P.A13(c121225nQ.A00.A00, C273418w.A0A(c121225nQ.A02), C18O.A0K(AbstractC121185nL.A05, Uri.encode(c121225nQ.A03)));
    }

    public int A01(EnumC124815uB enumC124815uB, String str) {
        C24750yX.A0G(str, 1);
        return ((C124825uC) this.A01.A00.get()).A01(enumC124815uB, str);
    }

    public void A02(EnumC124815uB enumC124815uB, String str) {
        C24750yX.A0G(str, 1);
        if (enumC124815uB == EnumC124815uB.A03) {
            C18P.A13(this.A00.A00, C273418w.A0A(this.A02), C18O.A0K(AbstractC121185nL.A04, Uri.encode(this.A03)));
        }
        ((C124825uC) C273418w.A0D(this.A01)).A04(enumC124815uB, str);
    }
}
