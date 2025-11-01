package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.3LP */
/* loaded from: classes2.dex */
public final class C3LP {
    public C3LP(int i) {
    }

    public String A00(EnumC680438g enumC680438g) {
        C24750yX.A0G(enumC680438g, 0);
        EnumC680438g enumC680438g2 = EnumC680438g.A04;
        C18P.A0K();
        C4A5 c4a5A03 = C1CO.A03();
        if (enumC680438g == enumC680438g2) {
            return C18O.A0k(c4a5A03, 72906150726795792L);
        }
        String strA0k = C18O.A0k(c4a5A03, 72906150726599182L);
        C2mC c2mC = AbstractC59312mB.A04;
        if (!c2mC.A04(C18P.A0K())) {
            return strA0k;
        }
        FbUserSession fbUserSessionA0K = C18P.A0K();
        C24750yX.A0G(fbUserSessionA0K, 0);
        return c2mC.A04(fbUserSessionA0K) ? "https://z-m-portal.fb.com/mobile/redirect/debug" : strA0k;
    }

    public String A01(EnumC680438g enumC680438g) {
        C24750yX.A0G(enumC680438g, 0);
        EnumC680438g enumC680438g2 = EnumC680438g.A04;
        C18P.A0K();
        C4A5 c4a5A03 = C1CO.A03();
        if (enumC680438g == enumC680438g2) {
            return C18O.A0k(c4a5A03, 72906150726861329L);
        }
        String strA0k = C18O.A0k(c4a5A03, 72906150726664719L);
        C2mC c2mC = AbstractC59312mB.A04;
        if (!c2mC.A04(C18P.A0K())) {
            return strA0k;
        }
        FbUserSession fbUserSessionA0K = C18P.A0K();
        C24750yX.A0G(fbUserSessionA0K, 0);
        return c2mC.A04(fbUserSessionA0K) ? "https://portal.fb.com/mobile/redirect/debug" : strA0k;
    }

    public C3LP() {
    }
}
