package p000X;

import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.BnQ */
/* loaded from: classes6.dex */
public final class C24911BnQ extends C1H4 {
    public final EnumC198219Yb A00;
    public final String A01;
    public final FbUserSession A02;

    public C24911BnQ(FbUserSession fbUserSession, EnumC198219Yb enumC198219Yb, String str) {
        C24750yX.A0G(str, 3);
        this.A02 = fbUserSession;
        this.A00 = enumC198219Yb;
        this.A01 = str;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c25151BrI;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(C0RG.A00, 100.0f, zA1b ? 1 : 0), 100.0f, zA1b ? 1 : 0), C0RG.A0Y, C2GD.ABSOLUTE, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A02;
        int iOrdinal = this.A00.ordinal();
        if (iOrdinal == zA1b) {
            c25151BrI = new C25151BrI(fbUserSession, Build.VERSION.SDK_INT < 31, this.A01);
        } else if (iOrdinal != 2) {
            c25151BrI = iOrdinal != 1 ? new C479929i() : new C25147BrE();
        } else {
            String str = this.A01;
            C24750yX.A0G(fbUserSession, 1);
            C24750yX.A0G(str, 2);
            C24897BnC c24897BnC = new C24897BnC();
            c24897BnC.A00 = fbUserSession;
            c24897BnC.A01 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25151BrI = c24897BnC;
        }
        return AbstractC165607oQ.A0Y(c25151BrI, c41681s6, c2h4A0V, c29xA01);
    }
}
