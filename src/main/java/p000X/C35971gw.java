package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1gw */
/* loaded from: classes2.dex */
public final class C35971gw {
    public InterfaceC76673fl A00;
    public final C35981gx A04 = (C35981gx) AbstractC272018e.A08(null, null, 16664);
    public final C35991gy A03 = (C35991gy) C272118f.A01(67888);
    public final C31351Sk A05 = (C31351Sk) C272118f.A01(68201);
    public final C31991Xn A02 = (C31991Xn) C272118f.A01(68262);
    public final C0M4 A01 = new C271918d((InterfaceC76673fl) null, 99345);

    public C35971gw(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    public boolean A00(FbUserSession fbUserSession) {
        try {
            C35981gx c35981gx = this.A04;
            C1F6 c1f6 = new C1F6();
            EnumC36231hP enumC36231hP = EnumC36231hP.A0B;
            C31991Xn c31991Xn = this.A02;
            if (C18N.A1X(C31991Xn.A01(c31991Xn), 72340009620541318L)) {
                enumC36231hP = EnumC36231hP.A0J;
            } else if (C18N.A1X(C31991Xn.A01(c31991Xn), 72340009621917590L)) {
                enumC36231hP = EnumC36231hP.A0I;
            }
            c1f6.A08(enumC36231hP);
            c1f6.A08(EnumC36231hP.A0N);
            c1f6.A08(EnumC36231hP.A0K);
            c1f6.A08(EnumC36231hP.A09);
            c1f6.A08(EnumC36231hP.A07);
            c1f6.A08(EnumC36231hP.A03);
            if (C18N.A1X(C1CO.A0A(fbUserSession), 36323002279218895L)) {
                c1f6.A08(C18N.A1X(C1CO.A08(), 36321507630859925L) ? EnumC36231hP.A0M : EnumC36231hP.A0H);
            }
            if (C18N.A1X(C1CO.A08(), 36323002279153358L)) {
                c1f6.A08(EnumC36231hP.A0E);
            }
            this.A01.get();
            if (C30367EJz.A00(fbUserSession)) {
                c1f6.A08(EnumC36231hP.A04);
                c1f6.A08(EnumC36231hP.A05);
                c1f6.A08(EnumC36231hP.A06);
            }
            c35981gx.A02(fbUserSession, c1f6.build());
            return true;
        } catch (Exception e) {
            C18960nH.A0J("UnifiedScoreSyncRunner", "Exception running UnifiedScoreSyncRunner", e);
            return false;
        }
    }
}
